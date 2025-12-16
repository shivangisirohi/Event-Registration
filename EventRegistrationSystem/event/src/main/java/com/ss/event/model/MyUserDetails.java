package com.ss.event.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
@Table(name ="users")
public class MyUserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String userid;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String surname;

    @Column(nullable = false)
    private String password;

    @ManyToOne
    @JoinColumn(name="role_id" , nullable = false)
    private Role role;

    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    private Long phoneNumber;
    @Column(nullable = false , unique = true)
    private String emailId;


}
