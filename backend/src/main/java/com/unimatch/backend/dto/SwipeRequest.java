package com.unimatch.backend.dto;

public class SwipeRequest {

    private Long fromUserId;
    private Long toUserId;
    private String type;

    public SwipeRequest() {
    }

    public Long getFromUserId() {
        return fromUserId;
    }

    public Long getToUserId() {
        return toUserId;
    }

    public String getType() {
        return type;
    }

    public void setFromUserId(Long fromUserId) {
        this.fromUserId = fromUserId;
    }

    public void setToUserId(Long toUserId) {
        this.toUserId = toUserId;
    }

    public void setType(String type) {
        this.type = type;
    }
}