package com.eventmanager.dto;

import com.eventmanager.enums.UserRole;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserDto {
    private Long id;
    private String username;
    private String email;
    private UserRole role;
    private LocalDateTime createdDate;
}