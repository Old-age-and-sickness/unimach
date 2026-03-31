package com.unimatch.backend.dto;

public class MyProfileUpdateRequest {

    private String nickname;
    private String university;
    private String gender;
    private Integer birthYear;
    private String bio;
    private String profileImageUrl;
    public MyProfileUpdateRequest() {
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
    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }
}