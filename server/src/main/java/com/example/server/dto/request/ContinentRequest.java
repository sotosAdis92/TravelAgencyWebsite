package com.example.server.dto.request;


import com.example.server.enums.ContinentNames;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ContinentRequest(
        @NotBlank(message = "Continent name cannot be blank")
        @Size(min = 4,max = 30, message = "Dont give continent names that are too short or too long")
        ContinentNames name,
        @Positive(message = "Population cannot be negative")
        Long population,
        @Positive(message = "Land area of continent cannot be negative")
        int landArea,
        String imageUrl,
        String mapUrl
) {
}
