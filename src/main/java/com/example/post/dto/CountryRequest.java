package com.example.post.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CountryRequest(
        @NotBlank(message = "Country name cannot be blank")
        @Size(min = 2, max = 100, message = "Country name must be between 2 and 100 characters")
        String name
) {}
