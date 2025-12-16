package com.ss.event.service;

import com.ss.event.dto.LocationDetailsDTO;
import com.ss.event.model.LocationDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service interface for managing event location data.
 */
public interface LocationService {
    /**
     * Creates a new location based on the provided details.
     */
    LocationDetails createLocation(LocationDetailsDTO dto);
    /**
     * Retrieves all locations available in the system.
     */
    List<LocationDetails> getAllLocations();

}
