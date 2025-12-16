package com.ss.event.service;

import com.ss.event.enums.RoleEnum;

/**
 * Interface for role-related business logic and role initialization.
 */
public interface RoleService {
    /**
     * Initializes default roles based on the RoleEnum if they don't exist in the DB.
     */
    void initializeDefaultRoles();
    /**
     * Fetches the role enum based on role name string.
     *
     * @param roleName The name of the role.
     * @return RoleEnum representing the role.
     */
    RoleEnum getRoleByName(String roleName);
}
