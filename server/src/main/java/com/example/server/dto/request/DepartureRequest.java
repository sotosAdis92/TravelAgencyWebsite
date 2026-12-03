package com.example.server.dto.request;

import com.example.server.enums.RoomType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public record DepartureRequest(
        @NotNull(message = "Date cannot be null")
        LocalDate date,
        @NotBlank(message = "Airport cannot be blank")
        String airport,
        @NotNull(message = "Date cannot be null")
        LocalTime time,
        @NotBlank(message = "Date cannot be null")
        RoomType roomType,
        Long tripId
) {
}
