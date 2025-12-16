package com.ss.event.security;

import com.ss.event.model.MyUserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserPrincipalRepository extends JpaRepository<MyUserDetails , Integer> {
   // Optional<UserPrincipal> findByUsername(String username);
    Optional<MyUserDetails> findByEmailId(String email);
}
