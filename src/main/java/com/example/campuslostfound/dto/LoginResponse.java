package com.example.campuslostfound.dto;

public class LoginResponse {

    private Long id;
    private String username;
    private String nickname;
    private String role;
    private String token;

    public LoginResponse() {
    }

    public LoginResponse(Long id, String username, String nickname, String role, String token) {
        this.id = id;
        this.username = username;
        this.nickname = nickname;
        this.role = role;
        this.token = token;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}