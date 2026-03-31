package com.unimatch.backend.dto;

public class ChatMessageSocketRequest {

    private Long matchId;
    private Long senderId;
    private String content;

    public ChatMessageSocketRequest() {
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