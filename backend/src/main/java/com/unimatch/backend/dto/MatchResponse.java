package com.unimatch.backend.dto;

public class MatchResponse {

    private Long matchId;
    private Long otherUserId;
    private String nickname;
    private String university;
    private String gender;
    private Integer birthYear;
    private String bio;

    public MatchResponse() {
    }

    public MatchResponse(Long matchId, Long otherUserId, String nickname, String university,
                         String gender, Integer birthYear, String bio) {
        this.matchId = matchId;
        this.otherUserId = otherUserId;
        this.nickname = nickname;
        this.university = university;
        this.gender = gender;
        this.birthYear = birthYear;
        this.bio = bio;
    }

    public Long getMatchId() {
        return matchId;
    }

    public Long getOtherUserId() {
        return otherUserId;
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

    public void setMatchId(Long matchId) {
        this.matchId = matchId;
    }

    public void setOtherUserId(Long otherUserId) {
        this.otherUserId = otherUserId;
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
}