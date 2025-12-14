package com.amalitech.models;

import com.amalitech.enumerators.Roles;

public class UserModel {
    private String userId;
    private String username;
    private String password;
    private String email;
    private Roles role;

    public UserModel(String userId, String username, String password, String email, Roles role) {
        this.userId = userId != null ? userId : java.util.UUID.randomUUID().toString();
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Roles getRole() {
        return role;
    }

    public void setRole(Roles role) {
        this.role = role;
    }

    public String toJSON() {
        return String.format("{\"userId\":\"%s\", \"username\":\"%s\", \"password\":\"%s\", \"email\":\"%s\", \"role\":\"%s\"}",
                             this.userId, this.username, this.password, this.email, this.role);
    }

    @Override
    public String toString() {
        return "UserModel{" +
               "userId='" + userId + '\'' +
               ", username='" + username + '\'' +
               ", email='" + email + '\'' +
               ", role=" + role +
               '}';
    }
}
