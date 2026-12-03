package com.example.server.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CountryRequest(
        @NotBlank(message = "Country name cannot be blank")
        String name,
        @NotNull(message = "Population of a country cannot be null")
        @Positive(message = "Population of a country cannot be negative")
        Long population,
        String imageUrl,
        String mapUrl,
        @NotNull(message = "Continent id cannot be null")
        @Positive(message = "Continent id must be positive")
        Long continentId
) {
}
