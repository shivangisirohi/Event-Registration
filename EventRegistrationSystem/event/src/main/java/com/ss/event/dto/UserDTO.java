package com.ss.event.dto;

import com.ss.event.enums.RoleEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private String Userid;

    private String name;
    private String surname;
    private String password;
    private String roleId;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private Long phoneNumber;
    private String emailId;
}
