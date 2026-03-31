package com.unimatch.backend.dto;

public class LoginResponse {

    private Long userId;
    private String nickname;
    private String accessToken;

    public LoginResponse() {
    }

    public LoginResponse(Long userId, String nickname, String accessToken) {
        this.userId = userId;
        this.nickname = nickname;
        this.accessToken = accessToken;
    }

    public Long getUserId() {
        return userId;
    }

    public String getNickname() {
        return nickname;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
}