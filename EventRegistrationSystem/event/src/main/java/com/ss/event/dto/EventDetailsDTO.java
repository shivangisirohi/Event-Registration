package com.ss.event.dto;

import com.ss.event.enums.EventStatus;
import com.ss.event.enums.EventType;
import com.ss.event.enums.LocationType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EventDetailsDTO{ // createEventRequestDTO
        private String eventId;
        private String organizerid;

        private String name;
        private String description;
       //  private Long venue; replacing this as we are using address and type instead by location ID
        private String venueAddress;
        private LocationType venueType;

        private LocalDateTime startDate , endDate;
        private Integer maxParticipants , currentParticipants;
        private Boolean idProofRequired ;
        private Double baseCost , earlyBirdCost;
        private LocalDateTime earlyBirdEndDate;
        private EventType eventType;

        private EventStatus status;
        private LocalDateTime createdAt , updatedAt;



    }


