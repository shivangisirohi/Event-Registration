package com.ss.event.repository;

import com.ss.event.model.CategoryDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ss.event.enums.EventType;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryDetails, String> {
    Optional<CategoryDetails> findByName(EventType name);
}
