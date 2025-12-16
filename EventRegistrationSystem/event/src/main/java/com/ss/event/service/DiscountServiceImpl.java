package com.ss.event.service;

import com.ss.event.dto.DiscountCodeDTO;
import com.ss.event.model.DiscountCode;
import com.ss.event.model.EventDetails;
import com.ss.event.model.MyUserDetails;
import com.ss.event.repository.DiscountRepository;
import com.ss.event.repository.EventRepository;
import com.ss.event.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for handling discount code logic.
 */
@Service
@RequiredArgsConstructor
public class DiscountServiceImpl implements DiscountService{
    private final DiscountRepository discountRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    /**
     * Creates and saves a new discount code for a specific event.
     * Automatically calculates discount amount from event's baseCost and earlyBirdCost difference.
     * Validates that the event exists and the discount code value is unique.
     *
     * @param dto DiscountCodeDTO containing discount details
     * @return success message after creation
     */
        @Override
        public String createDiscountCode(DiscountCodeDTO dto) {
            // Validate event existence
            EventDetails event = eventRepository.findById(dto.getEventId())
                    .orElseThrow(() -> new RuntimeException("Event not found"));
            
            // Check if the discount code string already exists to avoid duplicates
            if (discountRepository.existsByDiscountCode(dto.getDiscountCode())) {
                throw new RuntimeException("Discount code already exists");
            }

            // Calculate discount amount automatically from event details
            Double calculatedDiscount = calculateDiscountFromEvent(event);
            
            // Create new DiscountCode entity
            DiscountCode code = DiscountCode.builder()
                    .discountCode(dto.getDiscountCode())
                    .eventid(event)
                    .discount(calculatedDiscount) // Use calculated discount instead of dto.getDiscount()
                    .validFrom(dto.getValidFrom())
                    .validUntil(dto.getValidUntil())
                    .maxUsers(dto.getMaxUsers())
                    .currentUsers(0)
                    .isActive(true)
                    .build();

            discountRepository.save(code);
            return "Discount code created with calculated discount amount: " + calculatedDiscount;
        }
        
    /**
     * Calculates the discount amount based on the difference between base cost and early bird cost
     * @param event the event details
     * @return the calculated discount amount
     */
    private Double calculateDiscountFromEvent(EventDetails event) {
        if (event.getBaseCost() == null || event.getEarlyBirdCost() == null) {
            throw new RuntimeException("Event must have both base cost and early bird cost set");
        }
        
        Double discountAmount = event.getBaseCost() - event.getEarlyBirdCost();
        if (discountAmount <= 0) {
            throw new RuntimeException("Early bird cost must be less than base cost to create a discount");
        }
        
        return discountAmount;
    }
    
    /**
     * Validates if the discount code exists, belongs to the given event, and is still active.
     *
     * @param codeId  the ID of the discount code
     * @param eventId the ID of the event
     * @return true if the discount code is valid and usable
     */
        @Override
        public boolean validateCode(String codeId, String eventId) {
            return discountRepository.findById(codeId)
                    .filter(code -> code.getEventid().getEventId().equals(eventId))
                    .filter(code -> code.getIsActive() && code.getCurrentUsers() < code.getMaxUsers())
                    .isPresent();// If code passes both filters, it's valid
        }
        
    /**
     * Get the calculated discount amount for an event based on baseCost and earlyBirdCost
     * @param eventId the event ID
     * @return the calculated discount amount
     */
    @Override
    public Double getCalculatedDiscountForEvent(String eventId) {
        EventDetails event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        return calculateDiscountFromEvent(event);
    }

    @Override
    public List<DiscountCodeDTO> getAllDiscountCodes() {
        return discountRepository.findAll()
                .stream()
                .map(code -> modelMapper.map(code, DiscountCodeDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public DiscountCodeDTO getDiscountCodeById(String codeId) {
        DiscountCode code = discountRepository.findById(codeId)
                .orElseThrow(() -> new RuntimeException("Discount code not found"));
        return modelMapper.map(code, DiscountCodeDTO.class);
    }

    @Override
    public String updateDiscountCode(String codeId, DiscountCodeDTO dto) {
        DiscountCode code = discountRepository.findById(codeId)
                .orElseThrow(() -> new RuntimeException("Discount code not found"));
        
        if (dto.getDiscountCode() != null) {
            code.setDiscountCode(dto.getDiscountCode());
        }
        if (dto.getValidFrom() != null) {
            code.setValidFrom(dto.getValidFrom());
        }
        if (dto.getValidUntil() != null) {
            code.setValidUntil(dto.getValidUntil());
        }
        if (dto.getMaxUsers() != null) {
            code.setMaxUsers(dto.getMaxUsers());
        }
        if (dto.getIsActive() != null) {
            code.setIsActive(dto.getIsActive());
        }
        
        discountRepository.save(code);
        return "Discount code updated successfully";
    }

    @Override
    public String deleteDiscountCode(String codeId) {
        discountRepository.deleteById(codeId);
        return "Discount code deleted successfully";
    }
    }

