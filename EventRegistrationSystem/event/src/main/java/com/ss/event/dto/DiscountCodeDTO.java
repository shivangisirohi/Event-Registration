package com.ss.event.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DiscountCodeDTO {

    private String codeId;
    private String eventId;
    private String discountCode;
    // Removed discount field as it will be calculated automatically from event details
    private LocalDateTime validFrom , validUntil;
    private Integer maxUsers , currentUsers;
    private Boolean isActive;

    // Optional: Add a field to show the calculated discount amount (read-only)
    private Double calculatedDiscount;

}
