package com.ss.event.model;

import com.ss.event.enums.RoleEnum;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    @Column(name="role_name", nullable=false , unique = true)
    private String  roleName;
    public Role(String roleName){
        this.roleName =roleName;
    }
}
