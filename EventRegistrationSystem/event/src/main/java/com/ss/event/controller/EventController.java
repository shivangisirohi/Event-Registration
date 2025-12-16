package com.ss.event.controller;

import com.ss.event.dto.EventDetailsDTO;
import com.ss.event.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    @PostMapping("/create-event")
    public ResponseEntity<String> createEvent(@RequestBody EventDetailsDTO dto) {
        return ResponseEntity.ok(eventService.createEvent(dto));
    }

    @GetMapping("/getEvent")
    public ResponseEntity<List<EventDetailsDTO>> getAllEvents() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }
    @GetMapping("/organizer/{id}")
    public ResponseEntity<List<EventDetailsDTO>> getEventsByOrganizer(@PathVariable String id) {
        return ResponseEntity.ok(eventService.getEventsByOrganizer(id));
    }
    @GetMapping("/{eventId}")
    public ResponseEntity<EventDetailsDTO> getEventById(@PathVariable String eventId){
        return  ResponseEntity.ok(eventService.getEventById(eventId));

    }
    @PutMapping("/{eventId}")
    public ResponseEntity<String> updateEvent(@PathVariable String eventId, @RequestBody EventDetailsDTO dto) {
        return ResponseEntity.ok(eventService.updateEvent(eventId, dto));
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<String> deleteEvent(@PathVariable String eventId) {
        return ResponseEntity.ok(eventService.deleteEvent(eventId));
    }
}
