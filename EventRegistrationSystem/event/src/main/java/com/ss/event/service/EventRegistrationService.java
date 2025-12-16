package com.ss.event.service;

import com.ss.event.dto.EventRegistrationDTO;
import com.ss.event.model.EventRegistration;

import java.util.List;

public interface EventRegistrationService {
    String registerForEvent(EventRegistrationDTO dto);
    List<EventRegistrationDTO> getAllRegistrations();
    EventRegistrationDTO getRegistrationById(String registrationId);
    String updateRegistration(String registrationId, EventRegistrationDTO dto);
    String deleteRegistration(String registrationId);
    String cancelRegistration(String registrationId);
    List<EventRegistrationDTO> getRegistrationByUser(String userId);
    List<EventRegistrationDTO> getRegistrationByEvent(String eventId);
}
