package com.unimatch.backend.service;

import com.unimatch.backend.domain.Block;
import com.unimatch.backend.dto.BlockResponse;
import com.unimatch.backend.exception.BadRequestException;
import com.unimatch.backend.repository.BlockRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlockService {

    private final BlockRepository blockRepository;

    public BlockService(BlockRepository blockRepository) {
        this.blockRepository = blockRepository;
    }

    public BlockResponse blockUser(Long blockerUserId, Long blockedUserId) {
        if (blockerUserId.equals(blockedUserId)) {
            throw new BadRequestException("자기 자신을 차단할 수 없습니다.");
        }

        boolean alreadyBlocked = blockRepository.existsByBlockerUserIdAndBlockedUserId(blockerUserId, blockedUserId);
        if (alreadyBlocked) {
            throw new BadRequestException("이미 차단한 유저입니다.");
        }

        Block block = new Block();
        block.setBlockerUserId(blockerUserId);
        block.setBlockedUserId(blockedUserId);

        Block saved = blockRepository.save(block);

        return new BlockResponse(
                saved.getId(),
                saved.getBlockerUserId(),
                saved.getBlockedUserId(),
                "BLOCKED"
        );
    }

    public List<Block> getMyBlocks(Long blockerUserId) {
        return blockRepository.findByBlockerUserId(blockerUserId);
    }

    public boolean isBlockedBetween(Long userId1, Long userId2) {
        return blockRepository.existsByBlockerUserIdAndBlockedUserIdOrBlockedUserIdAndBlockerUserId(
                userId1, userId2,
                userId1, userId2
        );
    }
}