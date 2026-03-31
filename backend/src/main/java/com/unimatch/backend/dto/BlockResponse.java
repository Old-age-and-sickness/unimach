package com.unimatch.backend.dto;

public class BlockResponse {

    private Long blockId;
    private Long blockerUserId;
    private Long blockedUserId;
    private String result;

    public BlockResponse() {
    }

    public BlockResponse(Long blockId, Long blockerUserId, Long blockedUserId, String result) {
        this.blockId = blockId;
        this.blockerUserId = blockerUserId;
        this.blockedUserId = blockedUserId;
        this.result = result;
    }

    public Long getBlockId() {
        return blockId;
    }

    public Long getBlockerUserId() {
        return blockerUserId;
    }

    public Long getBlockedUserId() {
        return blockedUserId;
    }

    public String getResult() {
        return result;
    }

    public void setBlockId(Long blockId) {
        this.blockId = blockId;
    }

    public void setBlockerUserId(Long blockerUserId) {
        this.blockerUserId = blockerUserId;
    }

    public void setBlockedUserId(Long blockedUserId) {
        this.blockedUserId = blockedUserId;
    }

    public void setResult(String result) {
        this.result = result;
    }
}