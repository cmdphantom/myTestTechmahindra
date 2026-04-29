package com.example.post.dto;

public record CityResponse(
        Long id,
        String name,
        String zipCode,
        Long population,
        String description,
        CountryResponse country
) {}
