package com.unimatch.backend.dto;

public class SwipeByTokenRequest {

    private Long toUserId;
    private String type;

    public SwipeByTokenRequest() {
    }

    public Long getToUserId() {
        return toUserId;
    }

    public String getType() {
        return type;
    }

    public void setToUserId(Long toUserId) {
        this.toUserId = toUserId;
    }

    public void setType(String type) {
        this.type = type;
    }
}