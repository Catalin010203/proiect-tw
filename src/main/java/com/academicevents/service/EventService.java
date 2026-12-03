package com.academicevents.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.academicevents.dto.CreateEventRequest;
import com.academicevents.dto.EventResponse;
import com.academicevents.dto.RoomResponse;
import com.academicevents.model.Event;
import com.academicevents.model.EventStatus;
import com.academicevents.model.Room;
import com.academicevents.model.User;
import com.academicevents.repository.EventRepository;
import com.academicevents.repository.RoomRepository;
import com.academicevents.repository.UserRepository;

@Service
@Transactional(readOnly = true)
public class EventService {

    private static final List<EventStatus> BLOCKING_STATUSES = List.of(
            EventStatus.PENDING_APPROVAL,
            EventStatus.APPROVED
    );

    private final EventRepository eventRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public EventService(
            EventRepository eventRepository,
            RoomRepository roomRepository,
            UserRepository userRepository
    ) {
        this.eventRepository = eventRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    public List<RoomResponse> findAvailableRooms(
            LocalDateTime startDate,
            LocalDateTime endDate
    ) {
        validateDateRange(startDate, endDate);

        return roomRepository
                .findAvailableRooms(startDate, endDate, BLOCKING_STATUSES)
                .stream()
                .map(room -> new RoomResponse(
                        room.getId(),
                        room.getName(),
                        room.getBuilding()
                ))
                .toList();
    }

    @Transactional
    public EventResponse createEvent(
            CreateEventRequest request,
            String organizerEmail
    ) {
        validateDateRange(request.startDate(), request.endDate());

        User organizer = userRepository.findByEmailIgnoreCase(organizerEmail)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Utilizatorul organizator nu a fost găsit"
                ));

        Room room = roomRepository.findByIdForUpdate(request.roomId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Sala selectată nu există"
                ));

        boolean roomIsUnavailable = eventRepository.existsConflictingEvent(
                room.getId(),
                request.startDate(),
                request.endDate(),
                BLOCKING_STATUSES
        );

        if (roomIsUnavailable) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Sala nu mai este disponibilă în intervalul ales"
            );
        }

        Event event = new Event(
                request.title().trim(),
                request.description().trim(),
                request.startDate(),
                request.endDate(),
                room,
                organizer
        );

        Event savedEvent = eventRepository.save(event);
        return toResponse(savedEvent);
    }

    public List<EventResponse> findApprovedEvents() {
        return eventRepository
                .findAllByStatusOrderByStartDateAsc(EventStatus.APPROVED)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private void validateDateRange(
            LocalDateTime startDate,
            LocalDateTime endDate
    ) {
        if (startDate == null || endDate == null || !endDate.isAfter(startDate)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Data de încheiere trebuie să fie după data de început"
            );
        }
    }

    private EventResponse toResponse(Event event) {
        return new EventResponse(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getStartDate(),
                event.getEndDate(),
                event.getRoom().getName(),
                event.getRoom().getBuilding(),
                event.getOrganizer().getFirstName(),
                event.getOrganizer().getLastName(),
                event.getStatus()
        );
    }
}