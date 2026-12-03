package com.example.server.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ItineraryRequest(
        @Positive(message = "Day number cannot be negative")
        int dayNumber,
        @NotBlank(message = "Location cannot be blank")
        String location,
        @NotBlank(message = "Description cannot be blank")
        String description,
        String imageUrl,
        Long tripId
) {
}
