package com.ss.event.dto;

import com.ss.event.enums.EventStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventRegistrationDTO {
    private String registrationId;
    private String event;
    private String registrant;
    private String idProof;
    private String discountCodeValue;
    private Double finalFee;
    private LocalDateTime registrationDate;
    private EventStatus status;
    private Integer noOfPeople;
}

