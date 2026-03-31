package com.unimatch.backend.dto;

public class MessageSendByTokenRequest {

    private Long matchId;
    private String content;

    public MessageSendByTokenRequest() {
    }

    public Long getMatchId() {
        return matchId;
    }

    public String getContent() {
        return content;
    }

    public void setMatchId(Long matchId) {
        this.matchId = matchId;
    }

    public void setContent(String content) {
        this.content = content;
    }
}