package com.ss.event.service;

import com.ss.event.dto.PaymentDTO;

/**
 * Service interface for processing event-related payments.
 */
public interface PaymentService {
    /**
     * Processes a payment based on the provided payment DTO.
     */
    String makePayment(PaymentDTO dto);

}
