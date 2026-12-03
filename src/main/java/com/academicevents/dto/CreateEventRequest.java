package com.academicevents.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateEventRequest(

        @NotBlank(message = "Titlul este obligatoriu")
        @Size(max = 150, message = "Titlul poate avea cel mult 150 de caractere")
        String title,

        @NotBlank(message = "Descrierea este obligatorie")
        @Size(max = 5000, message = "Descrierea poate avea cel mult 5000 de caractere")
        String description,

        @NotNull(message = "Data și ora de început sunt obligatorii")
        @Future(message = "Evenimentul trebuie să înceapă în viitor")
        LocalDateTime startDate,

        @NotNull(message = "Data și ora de sfârșit sunt obligatorii")
        @Future(message = "Data și ora de sfârșit trebuie să fie în viitor")
        LocalDateTime endDate,

        @NotNull(message = "Trebuie selectată o sală")
        @Positive(message = "Identificatorul sălii nu este valid")
        Long roomId
) {
    @AssertTrue(message = "Data de încheiere trebuie să fie după data de început")
    public boolean isDateRangeValid() {
        return startDate == null
                || endDate == null
                || endDate.isAfter(startDate);
    }
}