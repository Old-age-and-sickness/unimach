package com.unimatch.backend.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Column(length = 500)
    private String profileImageUrl;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String nickname;

    @Column(nullable = false, length = 50)
    private String university;

    @Column(nullable = false)
    private Boolean verified = false;

    @Column(nullable = false, length = 10)
    private String gender;

    @Column(nullable = false)
    private Integer birthYear;

    @Column(length = 300)
    private String bio;

    @Column(nullable = false)
    private Boolean suspended = false;

    public User() {
    }

    public Long getId() {
        return id;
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
    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }
    public Boolean getSuspended() {
        return suspended;
    }

    public void setSuspended(Boolean suspended) {
        this.suspended = suspended;
    }
}