package com.unimatch.backend.dto;

public class MessageSendRequest {

    private Long matchId;
    private Long senderId;
    private String content;

    public MessageSendRequest() {
    }

    public Long getMatchId() {
        return matchId;
    }

    public Long getSenderId() {
        return senderId;
    }

    public String getContent() {
        return content;
    }

    public void setMatchId(Long matchId) {
        this.matchId = matchId;
    }

    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public void setContent(String content) {
        this.content = content;
    }
}