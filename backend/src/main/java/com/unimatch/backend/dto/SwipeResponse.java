package com.unimatch.backend.dto;

public class SwipeResponse {

    private Long swipeId;
    private String result;

    public SwipeResponse() {
    }

    public SwipeResponse(Long swipeId, String result) {
        this.swipeId = swipeId;
        this.result = result;
    }

    public Long getSwipeId() {
        return swipeId;
    }

    public String getResult() {
        return result;
    }

    public void setSwipeId(Long swipeId) {
        this.swipeId = swipeId;
    }

    public void setResult(String result) {
        this.result = result;
    }
}