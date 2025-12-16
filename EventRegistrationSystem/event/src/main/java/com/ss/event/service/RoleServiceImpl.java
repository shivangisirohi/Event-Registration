package com.ss.event.service;
import com.ss.event.enums.RoleEnum;
import com.ss.event.model.Role;
import com.ss.event.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Arrays;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository ;
    /**
     * Adds all enum roles to the database if they don't already exist.
     */
    @Override
    public void initializeDefaultRoles() {
        Arrays.stream(RoleEnum.values()).forEach(RoleEnum ->{
            if(!roleRepository.existsByRoleName(RoleEnum.name())){
                roleRepository.save(new Role(RoleEnum.name()));
            }

        });
    }
    /**
     * Converts role name string to RoleEnum after verifying from DB.
     */
    @Override
    public RoleEnum getRoleByName(String roleName) {
        return roleRepository.findByRoleName(roleName)
                .map(role -> RoleEnum.valueOf(role.getRoleName()))
                .orElseThrow(()-> new RuntimeException("ROle not found"));
    }
}
