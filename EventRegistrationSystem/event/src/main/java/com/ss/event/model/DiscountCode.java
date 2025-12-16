package com.ss.event.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Builder
@Entity
@Getter
@Setter
@Table(name = "discount_code")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiscountCode {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String codeId;

    @ManyToOne
    @JoinColumn(name = "event_id" , nullable = false)
    private EventDetails eventid;
    private String  discountCode;
    private Double discount;
    private LocalDateTime validFrom , validUntil;
    private Integer maxUsers , currentUsers;
    private Boolean isActive;

    /**
     * Calculates the discount amount based on the difference between base cost and early bird cost
     * @return the calculated discount amount
     */
    public Double calculateDiscountAmount() {
        if (eventid != null && eventid.getBaseCost() != null && eventid.getEarlyBirdCost() != null) {
            return eventid.getBaseCost() - eventid.getEarlyBirdCost();
        }
        return 0.0;
    }

    /**
     * Sets the discount amount automatically calculated from event details
     */
    public void setCalculatedDiscount() {
        this.discount = calculateDiscountAmount();
    }
}
