package com.academicevents.repository;

import com.academicevents.model.Event;
import com.academicevents.model.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findAllByStatusOrderByStartDateAsc(EventStatus status);

    @Query("""
            SELECT CASE WHEN COUNT(event) > 0 THEN true ELSE false END
            FROM Event event
            WHERE event.room.id = :roomId
                        AND event.status IN :blockingStatuses
                        AND event.startDate < :requestedEnd
                        AND event.endDate > :requestedStart 
            """)
    boolean existsConflictingEvent(
            @Param("roomId") Long roomId,
            @Param("requestedStart") LocalDateTime requestedStart,
            @Param("requestedEnd") LocalDateTime requestedEnd,
            @Param("blockingStatuses") Collection<EventStatus> blockingStatuses
    );
}
