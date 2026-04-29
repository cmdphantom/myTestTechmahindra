package com.example.post.service;

import com.example.post.dto.CountryRequest;
import com.example.post.dto.CountryResponse;
import com.example.post.model.Country;
import com.example.post.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CountryService {

    private final CountryRepository countryRepository;

    public List<CountryResponse> getAllCountries() {
        return countryRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CountryResponse createCountry(CountryRequest request) {
        Country country = new Country();
        country.setName(request.name());
        Country saved = countryRepository.save(country);
        return mapToResponse(saved);
    }

    public CountryResponse mapToResponse(Country country) {
        return new CountryResponse(country.getId(), country.getName());
    }
}
