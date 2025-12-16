package com.ss.event.dto;

import com.ss.event.enums.EventStatus;
import com.ss.event.model.EventRegistration;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
public class PaymentDTO {
    private String paymentId;
    private EventRegistration registration;
    private Double amount;
    private String paymentMode;
    private LocalDateTime paymentDate;
    private EventStatus status;
    private String transactionId;
}
