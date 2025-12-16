package com.ss.event.service;

import com.ss.event.dto.DiscountCodeDTO;
import com.ss.event.model.DiscountCode;

import java.util.List;

public interface DiscountService {
    String createDiscountCode(DiscountCodeDTO dto);
    List<DiscountCodeDTO> getAllDiscountCodes();
    DiscountCodeDTO getDiscountCodeById(String codeId);
    String updateDiscountCode(String codeId, DiscountCodeDTO dto);
    String deleteDiscountCode(String codeId);
    boolean validateCode(String codeId, String eventId);
    Double getCalculatedDiscountForEvent(String eventId);
}
