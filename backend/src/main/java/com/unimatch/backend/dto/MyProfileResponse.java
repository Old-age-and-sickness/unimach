package com.unimatch.backend.dto;

public class MyProfileResponse {

    private Long userId;
    private String nickname;
    private String university;
    private Boolean verified;
    private String gender;
    private Integer birthYear;
    private String bio;
    private String profileImageUrl;

    public MyProfileResponse() {
    }

    public MyProfileResponse(Long userId, String nickname, String university,
                             Boolean verified, String gender, Integer birthYear,
                             String bio, String profileImageUrl) {
        this.userId = userId;
        this.nickname = nickname;
        this.university = university;
        this.verified = verified;
        this.gender = gender;
        this.birthYear = birthYear;
        this.bio = bio;
        this.profileImageUrl = profileImageUrl;
    }

    public Long getUserId() {
        return userId;
    }

    public String getNickname() {
        return nickname;
    }

    public String getUniversity() {
        return university;
    }

    public Boolean getVerified() {
        return verified;
    }

    public String getGender() {
        return gender;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public String getBio() {
        return bio;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public void setVerified(Boolean verified) {
        this.verified = verified;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setBirthYear(Integer birthYear) {
        this.birthYear = birthYear;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }
}