package com.academicevents.repository;

import com.academicevents.model.EventStatus;
import com.academicevents.model.Room;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room,Long> {

    @Query("""
            SELECT room
            FROM Room room
            WHERE NOT EXISTS (
                        SELECT existingEvent.id
                        FROM Event existingEvent
                        WHERE existingEvent.room = room
                                    AND existingEvent.status IN :blockingStatuses
                                    AND existingEvent.startDate < :requestedEnd
                                    AND existingEvent.endDate > :requestedStart
                        )
                        """)
    List<Room> findAvailableRooms(
            @Param("requestedStart") LocalDateTime requestStart,
            @Param("requestedEnd") LocalDateTime requestEnd,
            @Param("blockingStatuses")Collection<EventStatus> blockingStatuses
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT room FROM Room room WHERE room.id = :roomId")
    Optional<Room> findByIdForUpdate(@Param("roomId") Long roomId);
}
