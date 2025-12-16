package com.ss.event.model;

import com.ss.event.enums.EventStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Builder
@Table(name = "payments")
@Data @NoArgsConstructor @AllArgsConstructor
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String paymentId;

    @OneToOne @JoinColumn(name ="registration_id" , nullable = false)
    private EventRegistration registration;
    private Double amount;
    private String paymentMode;
    private LocalDateTime paymentDate;
    private EventStatus status;
    private String transactionId;

}
