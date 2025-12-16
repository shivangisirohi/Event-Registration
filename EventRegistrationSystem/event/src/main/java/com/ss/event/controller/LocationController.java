package com.ss.event.controller;

import com.ss.event.dto.LocationDetailsDTO;
import com.ss.event.model.LocationDetails;
import com.ss.event.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/locations")
public class LocationController {
    private final LocationService locationService;

    @PostMapping
    public ResponseEntity<LocationDetails> create(@RequestBody LocationDetailsDTO dto){
        return ResponseEntity.ok(locationService.createLocation(dto));
    }
    @GetMapping
    public ResponseEntity<List<LocationDetails>> getAll() {
        return ResponseEntity.ok(locationService.getAllLocations());
    }
}
