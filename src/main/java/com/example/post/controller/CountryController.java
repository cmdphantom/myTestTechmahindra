package com.example.post.controller;

import com.example.post.dto.CountryRequest;
import com.example.post.dto.CountryResponse;
import com.example.post.dto.CityResponse;
import com.example.post.service.CountryService;
import com.example.post.service.CityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/countries")
@RequiredArgsConstructor
@Tag(name = "Country API", description = "Endpoints for managing countries and their cities")
public class CountryController {

    private final CountryService countryService;
    private final CityService cityService;

    @GetMapping
    @Operation(summary = "Get all countries")
    public List<CountryResponse> getCountries() {
        return countryService.getAllCountries();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new country")
    public CountryResponse createCountry(@Valid @RequestBody CountryRequest request) {
        return countryService.createCountry(request);
    }

    @GetMapping("/{countryId}/cities")
    @Operation(summary = "Get cities for a specific country with pagination")
    public Page<CityResponse> getCitiesByCountry(
            @PathVariable Long countryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return cityService.getCitiesByCountryId(countryId, PageRequest.of(page, size));
    }
}
