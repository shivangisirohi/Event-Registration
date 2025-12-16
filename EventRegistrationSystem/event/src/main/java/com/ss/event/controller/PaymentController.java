package com.ss.event.controller;

import com.ss.event.dto.PaymentDTO;
import com.ss.event.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments ")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<String> makePayment(@RequestBody  PaymentDTO dto) {
        return ResponseEntity.ok(paymentService.makePayment(dto));
    }
}
