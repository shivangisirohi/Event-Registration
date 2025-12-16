package com.ss.event.model;

import com.ss.event.enums.LocationType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Location_Details")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class LocationDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String locationId;
    private String address;
    @Enumerated(EnumType.STRING)
    private LocationType type;


}
