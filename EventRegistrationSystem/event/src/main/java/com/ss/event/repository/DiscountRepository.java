package com.ss.event.repository;

import com.ss.event.model.DiscountCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DiscountRepository extends JpaRepository<DiscountCode, String> {
    Optional<DiscountCode> findByDiscountCode(String discountCode);
    boolean existsByDiscountCode(String discountCode);
}
