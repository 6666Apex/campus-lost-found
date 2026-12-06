package com.example.campuslostfound.dto;

import java.time.LocalDateTime;

public class SysUserResponse {

    private Long id;

    private String username;

    private String nickname;

    private String role;

    private LocalDateTime createTime;

    // 无参构造方法
    public SysUserResponse() {
    }

    // 全参构造方法
    public SysUserResponse(
            Long id,
            String username,
            String nickname,
            String role,
            LocalDateTime createTime) {

        this.id = id;
        this.username = username;
        this.nickname = nickname;
        this.role = role;
        this.createTime = createTime;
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

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
}