package com.academicevents.dto;

import java.time.LocalDateTime;

import com.academicevents.model.EventStatus;

public record EventResponse(
        Long id,
        String title,
        String description,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String roomName,
        String building,
        String organizerFirstName,
        String organizerLastName,
        EventStatus status
) {
}