package com.ss.event.security;

import com.ss.event.dto.LoginRequestDTO;
import com.ss.event.dto.LoginResponseDTO;
import com.ss.event.model.MyUserDetails;
import com.ss.event.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor // (only works for final fields)
public class AuthController {
    private final UserService userService;
    private final  AuthenticationManager authenticationManager;
    private  final JwtTokenProvider tokenProvider;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request){
        // Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmailId(),
                        request.getPassword()
                )
        );
        //Get User details
        MyUserDetails user = userService.getUserByEmail(request.getEmailId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate JWT token
        String token = tokenProvider.generateToken(authentication);

        // Create response
        LoginResponseDTO response = new LoginResponseDTO(
                token,
                "Login successful",
                user.getUserid(),
                user.getEmailId(),   // ✅ emailId comes here
                user.getName(),      // ✅ name comes here
                user.getRole().getRoleName()
        );
        return ResponseEntity.ok(response);
    }
}
