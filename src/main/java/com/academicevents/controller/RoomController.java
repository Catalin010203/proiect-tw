package com.academicevents.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.academicevents.dto.RoomResponse;
import com.academicevents.service.EventService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final EventService eventService;

    public RoomController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/available")
    public List<RoomResponse> getAvailableRooms(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime startDate,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime endDate
    ) {
        return eventService.findAvailableRooms(startDate, endDate);
    }
}