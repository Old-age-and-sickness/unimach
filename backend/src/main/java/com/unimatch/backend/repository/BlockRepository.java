package com.unimatch.backend.repository;

import com.unimatch.backend.domain.Block;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BlockRepository extends JpaRepository<Block, Long> {

    List<Block> findByBlockerUserId(Long blockerUserId);

    Optional<Block> findByBlockerUserIdAndBlockedUserId(Long blockerUserId, Long blockedUserId);

    boolean existsByBlockerUserIdAndBlockedUserId(Long blockerUserId, Long blockedUserId);

    boolean existsByBlockerUserIdAndBlockedUserIdOrBlockedUserIdAndBlockerUserId(
            Long blockerUserId1, Long blockedUserId1,
            Long blockerUserId2, Long blockedUserId2
    );
}