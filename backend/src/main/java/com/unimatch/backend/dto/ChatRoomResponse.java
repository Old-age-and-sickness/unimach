package com.unimatch.backend.dto;

import java.time.LocalDateTime;

public class ChatRoomResponse {

    private Long matchId;
    private Long otherUserId;
    private String nickname;
    private String university;
    private String lastMessage;
    private LocalDateTime lastSentAt;

    public ChatRoomResponse() {
    }

    public ChatRoomResponse(Long matchId, Long otherUserId, String nickname,
                            String university, String lastMessage, LocalDateTime lastSentAt) {
        this.matchId = matchId;
        this.otherUserId = otherUserId;
        this.nickname = nickname;
        this.university = university;
        this.lastMessage = lastMessage;
        this.lastSentAt = lastSentAt;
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

    public String getLastMessage() {
        return lastMessage;
    }

    public LocalDateTime getLastSentAt() {
        return lastSentAt;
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

    public void setLastMessage(String lastMessage) {
        this.lastMessage = lastMessage;
    }

    public void setLastSentAt(LocalDateTime lastSentAt) {
        this.lastSentAt = lastSentAt;
    }
}