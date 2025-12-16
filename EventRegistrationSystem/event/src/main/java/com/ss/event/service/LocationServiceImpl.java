package com.ss.event.service;

import com.ss.event.dto.LocationDetailsDTO;
import com.ss.event.enums.LocationType;
import com.ss.event.model.LocationDetails;
import com.ss.event.repository.LocationRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
/**
 * Implementation of LocationService to handle business logic
 * related to event venue (location) creation and retrieval.
 */
@Service
@RequiredArgsConstructor

public class LocationServiceImpl implements LocationService{
    private final LocationRepository locationRepository;

    /**
     * Creates a new location using data from the DTO.
     */
    @Override
    public LocationDetails createLocation(LocationDetailsDTO dto) {
        LocationDetails location = new LocationDetails();
        location.setAddress(dto.getAddress());
        location.setType(LocationType.valueOf(dto.getType().toUpperCase()));
        return locationRepository.save(location);
    }
    /**
     * Returns all stored location entities.
     */
    @Override
    public List<LocationDetails> getAllLocations() {

        return locationRepository.findAll();
    }
}
