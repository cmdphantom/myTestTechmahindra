package com.example.post.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CityRequest(
        @NotBlank(message = "City name cannot be blank")
        @Size(min = 2, max = 100, message = "City name must be between 2 and 100 characters")
        String name,

        @NotBlank(message = "Zip code cannot be blank")
        @Size(min = 3, max = 10, message = "Zip code must be between 3 and 10 characters")
        String zipCode,

        @NotNull(message = "Population cannot be null")
        @Min(value = 0, message = "Population cannot be negative")
        Long population,

        @Size(max = 500, message = "Description cannot exceed 500 characters")
        String description,

        @NotNull(message = "Country ID cannot be null")
        Long countryId
) {}
