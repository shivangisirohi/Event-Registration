package com.ss.event.controller;

import com.ss.event.dto.DiscountCodeDTO;
import com.ss.event.service.DiscountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/discounts")
public class DiscountCodeController {
    private final DiscountService discountService;

    @PostMapping("/create")
    public ResponseEntity<String> createDiscountCode(@RequestBody DiscountCodeDTO dto) {
        return ResponseEntity.ok(discountService.createDiscountCode(dto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<DiscountCodeDTO>> getAllDiscountCodes() {
        return ResponseEntity.ok(discountService.getAllDiscountCodes());
    }

    @GetMapping("/validate")
    public ResponseEntity<Boolean> validate(@RequestParam String codeId , @RequestParam String eventId){
        return ResponseEntity.ok(discountService.validateCode(codeId, eventId));
    }

    @GetMapping("/calculate/{eventId}")
    public ResponseEntity<Double> getCalculatedDiscount(@PathVariable String eventId){
        return ResponseEntity.ok(discountService.getCalculatedDiscountForEvent(eventId));
    }
}
