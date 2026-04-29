package com.example.post.controller;

import com.example.post.dto.CityRequest;
import com.example.post.dto.CityResponse;
import com.example.post.service.CityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
@Tag(name = "City API", description = "Endpoints for managing individual city details")
public class CityController {

    private final CityService cityService;

    @GetMapping("/{cityId}")
    @Operation(summary = "Get city details by ID")
    public ResponseEntity<CityResponse> getCityById(@PathVariable Long cityId) {
        return cityService.getCityById(cityId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new city")
    public CityResponse createCity(@Valid @RequestBody CityRequest request) {
        return cityService.createCity(request);
    }
}
