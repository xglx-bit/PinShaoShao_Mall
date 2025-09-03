package com.xlx.xg.user.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserEntity {

    // Primary key ID
    private Integer id;

    // User name
    private String userName;

    // User UUID
    private String userUuid;

    // Email address
    private String email;

    // Encrypted password
    private String password;

    // Phone number
    private String phoneNumber;

    // Avatar URL
    private String avatarUrl;

    // Gender: 0 - unknown, 1 - male, 2 - female
    private Integer gender;

    // User level
    private Integer level;

    // Membership points
    private Integer memberPoints;

    // Account status: 0 - disabled, 1 - enabled, 2 - locked
    private Integer accountStatus;

    // Soft delete flag: 0 - active, 1 - deleted
    private Integer isDeleted;

    // UUID of the creator
    private String createBy;

    // Record creation time
    private LocalDateTime createTime;

    // Last update time
    private LocalDateTime updateTime;

    // Last login time
    private LocalDateTime lastLoginTime;

    // Version number for optimistic locking
    private Integer version;
}
