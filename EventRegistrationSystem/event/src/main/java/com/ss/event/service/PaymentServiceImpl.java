package com.ss.event.service;

import com.ss.event.dto.PaymentDTO;
import com.ss.event.enums.EventStatus;
import com.ss.event.model.EventRegistration;
import com.ss.event.model.Payment;
import com.ss.event.repository.EventRegistrationRepository;
import com.ss.event.repository.EventRepository;
import com.ss.event.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Implementation of PaymentService to handle logic for event fee payments.
 */
@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService{
    private final EventRegistrationRepository registrationRepository;
    private  final PaymentRepository paymentRepository;
    /**
     * Creates a payment record for a given event registration.
     * Automatically generates a unique transaction ID and marks the payment as successful.
     */
    @Override
    public String makePayment(PaymentDTO dto) {
        // Find registration by ID
        EventRegistration registration = registrationRepository.findById(dto.getRegistration().getRegistrationId())
                .orElseThrow(()-> new RuntimeException("Registration not found"));
        // Create a new payment entry
        Payment payment = Payment.builder()
                .registration(registration)
                .amount(dto.getAmount())
                .paymentMode(dto.getPaymentMode())
                .paymentDate(LocalDateTime.now())
                .status(EventStatus.SUCCESS) // Mark payment as successful
                .transactionId(UUID.randomUUID().toString())
                .build();
        // Save to repository
        paymentRepository.save(payment);
        return "Payment successful";


    }
}
