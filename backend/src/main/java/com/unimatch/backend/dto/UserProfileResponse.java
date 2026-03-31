package com.unimatch.backend.dto;

public class UserProfileResponse {

    private Long userId;
    private String nickname;
    private String university;
    private String gender;
    private Integer birthYear;
    private String bio;
    private Boolean verified;
    private String profileImageUrl;

    public UserProfileResponse() {
    }

    public UserProfileResponse(Long userId, String nickname, String university,
                               String gender, Integer birthYear, String bio,
                               Boolean verified, String profileImageUrl) {
        this.userId = userId;
        this.nickname = nickname;
        this.university = university;
        this.gender = gender;
        this.birthYear = birthYear;
        this.bio = bio;
        this.verified = verified;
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

    public String getGender() {
        return gender;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public String getBio() {
        return bio;
    }

    public Boolean getVerified() {
        return verified;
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

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setBirthYear(Integer birthYear) {
        this.birthYear = birthYear;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public void setVerified(Boolean verified) {
        this.verified = verified;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }
}