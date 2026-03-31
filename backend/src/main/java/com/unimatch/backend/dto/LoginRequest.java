package com.unimatch.backend.dto;

public class LoginRequest {

    private String nickname;
    private Integer birthYear;

    public LoginRequest() {
    }

    public String getNickname() {
        return nickname;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setBirthYear(Integer birthYear) {
        this.birthYear = birthYear;
    }
}