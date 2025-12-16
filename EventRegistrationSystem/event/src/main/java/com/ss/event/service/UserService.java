package com.ss.event.service;

import com.ss.event.dto.UserDTO;
import com.ss.event.model.MyUserDetails;

import java.util.List;
import java.util.Optional;
/**
 * Interface for user management and user account operations.
 */
public interface UserService {
    /**
     * Registers a new user.
     */
    String registerUser(UserDTO dto);
    /**
     * Finds user by email.
     */
    Optional<MyUserDetails> getUserByEmail(String emailId);
    /**
     * Retrieves user details by user ID.
     */
    UserDTO getUserById(String  userId);
    /**
     * Fetches all registered users.
     */
    List<UserDTO> getAllUsers();
    /**
     * Updates the profile details of the user.
     */
    String updatedUserProfile(String userId , UserDTO dto );
}
