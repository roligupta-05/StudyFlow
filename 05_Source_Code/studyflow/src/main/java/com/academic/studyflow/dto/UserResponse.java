package com.academic.studyflow.dto;

import com.academic.studyflow.model.User;

public record UserResponse(String userId, String name, String email) {
    public static UserResponse from(User user) {
        return new UserResponse(user.getUserId(), user.getName(), user.getEmail());
    }
}
