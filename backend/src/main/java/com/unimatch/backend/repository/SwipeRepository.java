package com.unimatch.backend.repository;

import com.unimatch.backend.domain.Swipe;
import com.unimatch.backend.domain.SwipeType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SwipeRepository extends JpaRepository<Swipe, Long> {

    Optional<Swipe> findByFromUserIdAndToUserId(Long fromUserId, Long toUserId);

    Optional<Swipe> findByFromUserIdAndToUserIdAndType(Long fromUserId, Long toUserId, SwipeType type);

    List<Swipe> findByFromUserId(Long fromUserId);
}