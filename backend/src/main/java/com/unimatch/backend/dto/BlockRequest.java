package com.unimatch.backend.dto;

public class BlockRequest {

    private Long blockedUserId;

    public BlockRequest() {
    }

    public Long getBlockedUserId() {
        return blockedUserId;
    }

    public void setBlockedUserId(Long blockedUserId) {
        this.blockedUserId = blockedUserId;
    }
}