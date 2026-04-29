package com.example.post.service;

import com.example.post.dto.CityRequest;
import com.example.post.dto.CityResponse;
import com.example.post.dto.CountryResponse;
import com.example.post.model.City;
import com.example.post.model.Country;
import com.example.post.repository.CityRepository;
import com.example.post.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CityService {

    private final CityRepository cityRepository;
    private final CountryRepository countryRepository;

    public Page<CityResponse> getCitiesByCountryId(Long countryId, Pageable pageable) {
        return cityRepository.findByCountryId(countryId, pageable)
                .map(this::mapToResponse);
    }

    public Optional<CityResponse> getCityById(Long cityId) {
        return cityRepository.findById(cityId)
                .map(this::mapToResponse);
    }

    public CityResponse createCity(CityRequest request) {
        Country country = countryRepository.findById(request.countryId())
                .orElseThrow(() -> new NoSuchElementException("Country not found with id: " + request.countryId()));

        City city = new City();
        city.setName(request.name());
        city.setZipCode(request.zipCode());
        city.setPopulation(request.population());
        city.setDescription(request.description());
        city.setCountry(country);

        City saved = cityRepository.save(city);
        return mapToResponse(saved);
    }

    private CityResponse mapToResponse(City city) {
        return new CityResponse(
                city.getId(),
                city.getName(),
                city.getZipCode(),
                city.getPopulation(),
                city.getDescription(),
                new CountryResponse(city.getCountry().getId(), city.getCountry().getName())
        );
    }
}
