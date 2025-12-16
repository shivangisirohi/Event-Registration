package com.ss.event.service;

import com.ss.event.dto.EventDetailsDTO;
import com.ss.event.model.EventDetails;

import java.time.LocalDate;
import java.util.List;

/**
 * Service interface for managing event lifecycle operations.
 */
public interface EventService {
    /**
     * Creates a new event using the given details.
     */
    String createEvent(EventDetailsDTO dto);

    /**
     * Returns all events available in the system.
     */
    List<EventDetailsDTO> getAllEvents();

    /**
     * Retrieves events organized by a specific user.
     */
    List<EventDetailsDTO> getEventsByOrganizer(String organizerId);

    /**
     * Returns a specific event by its ID.
     */
    EventDetailsDTO getEventById(String eventId);

    /**
     * Updates an existing event's information.
     */
    String updateEvent(String eventId, EventDetailsDTO dto);

    /**
     * Deletes an event by its ID.
     */
    String deleteEvent(String eventId);
}