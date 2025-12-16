package com.ss.event.repository;

import com.ss.event.model.MyUserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<MyUserDetails, String> {
    Optional<MyUserDetails> findById(String  userId);
    Optional<MyUserDetails> findByEmailId(String emailId);
    boolean existsByEmailId(String emailId);
}
