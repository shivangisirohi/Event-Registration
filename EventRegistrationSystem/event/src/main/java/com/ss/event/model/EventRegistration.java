package com.ss.event.model;

import com.ss.event.enums.EventStatus;
import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Entity
@Table(name = "event_registration")
@Data @NoArgsConstructor @AllArgsConstructor
public class EventRegistration {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String registrationId;

    @ManyToOne @JoinColumn(name = "event_id" , nullable = false)
    private EventDetails event;
    @ManyToOne @JoinColumn(name = "user_id" , nullable = false)
    private MyUserDetails registrant;

    private String idProof;
    @ManyToOne
    @JoinColumn(name= "discount_code")
    private DiscountCode discountCode;

    private Double finalFee;
    private LocalDateTime registrationDate;
    private EventStatus status;
    private Integer noOfPeople;


}
