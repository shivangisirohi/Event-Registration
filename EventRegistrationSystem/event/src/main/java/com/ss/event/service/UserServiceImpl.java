package com.ss.event.service;

import com.ss.event.config.ModelMapperConfig;
import com.ss.event.dto.UserDTO;
import com.ss.event.model.MyUserDetails;
import com.ss.event.model.Role;
import com.ss.event.repository.RoleRepository;
import com.ss.event.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementation of UserService to handle registration, profile updates,
 * and retrieval of user data.
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl  implements UserService{
    private final UserRepository userrepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private final RoleRepository roleRepository;

    /**
     * Registers a new user if the email isn't already registered.
     */
    @Override
    public String registerUser(UserDTO dto) {
        if(userrepository.existsByEmailId(dto.getEmailId())){
            throw new RuntimeException("user already exists with this email");
        }
        // Build user entity from DTO
        MyUserDetails user = new MyUserDetails();
        user.setName(dto.getName());
        user.setSurname(dto.getSurname());
        user.setEmailId(dto.getEmailId());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setCreated_at(LocalDateTime.now());
        user.setPhoneNumber(dto.getPhoneNumber());
        // Set role
        Role role = roleRepository.findById(dto.getRoleId())
                        .orElseThrow(()-> new RuntimeException("Invalid role"));
        user.setRole(role);
        userrepository.save(user);
        return "MyUserDetails registered successfully";
    }
    /**
     * Returns an optional UserDetails object based on email.
     */
    @Override
    public Optional<MyUserDetails> getUserByEmail(String emailId) {
        return userrepository.findByEmailId(emailId);
    }
    /**
     * Fetches user details by ID and maps to DTO.
     */
    @Override
    public UserDTO getUserById(String userId) {
        MyUserDetails user = userrepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("MyUserDetails not found"));

        return modelMapper.map(user, UserDTO.class);

    }
    /**
     * Returns all users in DTO format.
     */

    @Override
    public List<UserDTO> getAllUsers() {
        return userrepository.findAll()
                .stream()
                .map(user -> modelMapper.map(user , UserDTO.class))
                .collect(Collectors.toList());
    }
    /**
     * Updates a user's profile information like name, phone, and surname.
     */
    @Override
    public String updatedUserProfile(String userId, UserDTO dto) {
        MyUserDetails user = userrepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("MyUserDetails not found"));
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setName(dto.getName());
        user.setSurname(dto.getSurname());
        user.setUpdated_at(LocalDateTime.now());
        userrepository.save(user);
        return "Profile updated";
    }
}
