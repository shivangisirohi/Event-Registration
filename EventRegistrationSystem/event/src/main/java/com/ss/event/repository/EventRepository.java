package com.ss.event.repository;

import com.ss.event.enums.EventStatus;
import com.ss.event.model.EventDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<EventDetails, String> {
    List<EventDetails> findByOrganizer_Userid(String userId);

    List<EventDetails> findByStatus(EventStatus status);
   // List<EventDetails> findByOrganizerid_Userid(String Userid);

    @Query("SELECT e FROM EventDetails e WHERE e.startDate >= :start AND e.endDate <= :end")
    List<EventDetails> findEventsBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);



}
