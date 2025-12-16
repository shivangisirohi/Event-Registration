package com.ss.event.repository;


import com.ss.event.model.EventRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRegistrationRepository extends JpaRepository<EventRegistration, String> {
    List<EventRegistration> findByRegistrant_Userid(String userId);
    List<EventRegistration> findByEvent_EventId(String eventId);

}

