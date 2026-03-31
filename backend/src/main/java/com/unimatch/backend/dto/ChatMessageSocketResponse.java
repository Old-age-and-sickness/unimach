package com.unimatch.backend.dto;

import java.time.LocalDateTime;

public class ChatMessageSocketResponse {

    private Long messageId;
    private Long matchId;
    private Long senderId;
    private String content;
    private LocalDateTime sentAt;

    public ChatMessageSocketResponse() {
    }

    public ChatMessageSocketResponse(Long messageId, Long matchId, Long senderId, String content, LocalDateTime sentAt) {
        this.messageId = messageId;
        this.matchId = matchId;
        this.senderId = senderId;
        this.content = content;
        this.sentAt = sentAt;
    }

    public Long getMessageId() {
        return messageId;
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

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setMessageId(Long messageId) {
        this.messageId = messageId;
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

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }
}