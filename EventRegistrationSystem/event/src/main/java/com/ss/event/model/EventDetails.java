package com.ss.event.model;

import com.ss.event.enums.EventStatus;
import com.ss.event.enums.EventType;
import com.ss.event.enums.LocationType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="event_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String eventId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organizer_id" , nullable = false)
    private MyUserDetails organizer;
    private String name;
    private String description;
    //Replace venue ID with full details ,  changes made here  private LocationDetails venue;
    private String venueAddress;

    @Enumerated(EnumType.STRING)
    private LocationType venueType;
    private LocalDateTime startDate , endDate;
    private Integer maxParticipants , currentParticipants;
    private Boolean idProofRequired ;
    private Double baseCost , earlyBirdCost;
    private LocalDateTime earlyBirdEndDate;

    @Enumerated(EnumType.STRING)
    @JoinColumn(name = "event_type" )
    private EventType  eventType;

    @Enumerated(EnumType.STRING)
    private EventStatus status;
    private LocalDateTime createdAt , updatedAt;



}
