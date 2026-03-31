package com.unimatch.backend.service;

import com.unimatch.backend.domain.Block;
import com.unimatch.backend.domain.Swipe;
import com.unimatch.backend.domain.User;
import com.unimatch.backend.dto.CardResponse;
import com.unimatch.backend.repository.BlockRepository;
import com.unimatch.backend.repository.SwipeRepository;
import com.unimatch.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CardService {

    private final UserRepository userRepository;
    private final SwipeRepository swipeRepository;
    private final BlockRepository blockRepository;

    public CardService(UserRepository userRepository,
                       SwipeRepository swipeRepository,
                       BlockRepository blockRepository) {
        this.userRepository = userRepository;
        this.swipeRepository = swipeRepository;
        this.blockRepository = blockRepository;
    }

    public List<CardResponse> getCandidateCards(Long userId) {
        List<Swipe> mySwipes = swipeRepository.findByFromUserId(userId);
        List<Long> excludedIds = new ArrayList<>();

        for (Swipe swipe : mySwipes) {
            excludedIds.add(swipe.getToUserId());
        }

        List<Block> myBlocks = blockRepository.findByBlockerUserId(userId);
        for (Block block : myBlocks) {
            excludedIds.add(block.getBlockedUserId());
        }

        List<User> users;

        if (excludedIds.isEmpty()) {
            users = userRepository.findByVerifiedTrueAndSuspendedFalseAndIdNot(userId);
        } else {
            users = userRepository.findByVerifiedTrueAndSuspendedFalseAndIdNotAndIdNotIn(userId, excludedIds);
        }

        List<CardResponse> result = new ArrayList<>();

        for (User user : users) {
            boolean blockedBetween = blockRepository
                    .existsByBlockerUserIdAndBlockedUserIdOrBlockedUserIdAndBlockerUserId(
                            userId, user.getId(),
                            userId, user.getId()
                    );

            if (blockedBetween) {
                continue;
            }

            CardResponse card = new CardResponse(
                    user.getId(),
                    user.getNickname(),
                    user.getUniversity(),
                    user.getGender(),
                    user.getBirthYear(),
                    user.getBio(),
                    user.getProfileImageUrl()
            );
            result.add(card);
        }

        return result;
    }
}