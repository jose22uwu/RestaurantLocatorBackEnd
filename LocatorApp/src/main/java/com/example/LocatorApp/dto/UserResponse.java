package com.example.LocatorApp.dto;

import com.example.LocatorApp.entity.User;

import java.time.Instant;

public class UserResponse {

    private Long id;
    private String emailAddress;
    private Instant createdAt;

    public UserResponse() {
    }

    public UserResponse(Long id, String emailAddress, Instant createdAt) {
        this.id = id;
        this.emailAddress = emailAddress;
        this.createdAt = createdAt;
    }

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getEmailAddress(), user.getCreatedAt());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
