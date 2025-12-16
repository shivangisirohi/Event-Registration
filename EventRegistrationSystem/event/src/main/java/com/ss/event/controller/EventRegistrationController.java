package com.ss.event.controller;

import com.ss.event.dto.EventRegistrationDTO;
import com.ss.event.service.EventRegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/registrations")
public class EventRegistrationController {
    private final EventRegistrationService registrationService;

    @PostMapping("/register")
    public ResponseEntity<String> registerForEvent(@RequestBody EventRegistrationDTO dto) {
        return ResponseEntity.ok(registrationService.registerForEvent(dto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<EventRegistrationDTO>> getAllRegistrations() {
        return ResponseEntity.ok(registrationService.getAllRegistrations());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<EventRegistrationDTO>> getByUser(@PathVariable String userId) {
        return ResponseEntity.ok(registrationService.getRegistrationByUser(userId));
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<EventRegistrationDTO>> getByEvent(@PathVariable String eventId) {
        return ResponseEntity.ok(registrationService.getRegistrationByEvent(eventId));
    }
}
