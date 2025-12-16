package com.ss.event.security;

import com.ss.event.model.MyUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private  UserPrincipalRepository userPrincipalRepository;

    public CustomUserDetailsService(UserPrincipalRepository userPrincipalRepository) {
        this.userPrincipalRepository = userPrincipalRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String emailId) throws UsernameNotFoundException {
        MyUserDetails user = userPrincipalRepository.findByEmailId(emailId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + emailId));

        // ✅ Step 2: Wrap entity inside UserPrincipal
        return new UserPrincipal(user);
    }
}

