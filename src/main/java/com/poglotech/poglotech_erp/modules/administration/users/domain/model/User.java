package com.poglotech.poglotech_erp.modules.administration.users.domain.model;

import com.poglotech.poglotech_erp.modules.administration.users.domain.enums.UserStatus;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
public class User {
    public int userId;
    public UUID publicId;
    public String username;
    public String password;
    public String avatarUrl;
    public UserStatus userStatus;
    public LocalDateTime lastLogin;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;
}
