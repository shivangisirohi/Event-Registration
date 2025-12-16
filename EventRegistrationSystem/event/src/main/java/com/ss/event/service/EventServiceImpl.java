package com.ss.event.service;


import com.ss.event.dto.EventDetailsDTO;
import com.ss.event.model.EventDetails;
import com.ss.event.model.LocationDetails;
import com.ss.event.model.MyUserDetails;
import com.ss.event.repository.CategoryRepository;
import com.ss.event.repository.EventRepository;
import com.ss.event.repository.LocationRepository;
import com.ss.event.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of EventService to handle event creation, updating, deletion and retrieval.
 */
@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final LocationRepository locationRepository;
    private final ModelMapper modelMapper;
    @Override
    /**
     * Creates a new event with organizer and location validation.
     */
    @Transactional
    public String createEvent(EventDetailsDTO dto) {
        // Validate if organizer exist
        MyUserDetails organiser = userRepository.findById(dto.getOrganizerid())
                .orElseThrow(() -> new RuntimeException("organizer not found"));
        //Validate venue is created or not
        LocationDetails venue = locationRepository.findByAddressAndType(dto.getVenueAddress(), dto.getVenueType())
                .orElseGet(()-> {
                    LocationDetails newLocation = LocationDetails.builder()
                            .address(dto.getVenueAddress())
                            .type(dto.getVenueType())
                            .build();
                    return locationRepository.save(newLocation);
                        });
        //Validate Dates
        if(dto.getStartDate().isAfter(dto.getEndDate())){
            throw new IllegalArgumentException("start date must be before end date ");
        }
        if(dto.getEarlyBirdEndDate() !=null && dto.getEarlyBirdEndDate().isAfter(dto.getStartDate())){
            throw new IllegalArgumentException("Early bird end date must be before start date ");
        }
        //Map DTO to EventDetails entity
        EventDetails event = EventDetails.builder()
                            .organizer(organiser)
                            .venueAddress(venue.getAddress())
                            .venueType(venue.getType())
                            .name(dto.getName())
                            .description(dto.getDescription())
                            .startDate(dto.getStartDate())
                            .endDate(dto.getEndDate())
                            .maxParticipants(dto.getMaxParticipants())
                            .currentParticipants(0)
                            .idProofRequired(dto.getIdProofRequired())
                .baseCost(dto.getBaseCost())
                .earlyBirdCost(dto.getEarlyBirdCost())
                .earlyBirdEndDate(dto.getEarlyBirdEndDate())
                .eventType(dto.getEventType())
                .status (dto.getStatus())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        eventRepository.save(event);
        return "event created successfully";
    }
    /**
     * Returns all events as a list of DTOs.
     */
    @Override
    public List<EventDetailsDTO> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(event -> modelMapper.map(event , EventDetailsDTO.class))
                .collect(Collectors.toList());

    }
    /**
     * Returns events created by a specific organizer.
     */
    @Override
    public List<EventDetailsDTO> getEventsByOrganizer(String organizerId) {
        return eventRepository.findByOrganizer_Userid(organizerId)
                .stream()
                .map(event -> modelMapper.map(event , EventDetailsDTO.class))
                .collect(Collectors.toList());
    }
    /**
     * Fetch a single event by its ID.
     */
    @Override
    public EventDetailsDTO getEventById(String eventId) {
        EventDetails event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        return modelMapper.map(event, EventDetailsDTO.class);
    }
    /**
     * Update an existing event's details using the provided DTO.
     */
    @Override
    public String updateEvent(String eventId, EventDetailsDTO dto) {
        EventDetails event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        // Overwrite existing values
        modelMapper.map(dto, event);
        event.setUpdatedAt(LocalDateTime.now());
        eventRepository.save(event);
        return "Event updated successfully";
    }
    /**
     * Delete the event identified by the provided ID.
     */
    @Override
    public String deleteEvent(String eventId) {
        eventRepository.deleteById(eventId);
        return "Event deleted successfully";
    }
}
