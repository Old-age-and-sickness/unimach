package com.unimatch.backend.service;

import com.unimatch.backend.domain.Match;
import com.unimatch.backend.domain.Swipe;
import com.unimatch.backend.domain.SwipeType;
import com.unimatch.backend.dto.SwipeRequest;
import com.unimatch.backend.dto.SwipeResponse;
import com.unimatch.backend.repository.MatchRepository;
import com.unimatch.backend.repository.SwipeRepository;
import org.springframework.stereotype.Service;

@Service
public class SwipeService {

    private final SwipeRepository swipeRepository;
    private final MatchRepository matchRepository;

    public SwipeService(SwipeRepository swipeRepository, MatchRepository matchRepository) {
        this.swipeRepository = swipeRepository;
        this.matchRepository = matchRepository;
    }

    public SwipeResponse swipe(SwipeRequest request) {
        if (request.getFromUserId().equals(request.getToUserId())) {
            throw new com.unimatch.backend.exception.BadRequestException("자기 자신에게 swipe할 수 없습니다.");
        }

        boolean alreadySwiped = swipeRepository
                .findByFromUserIdAndToUserId(request.getFromUserId(), request.getToUserId())
                .isPresent();

        if (alreadySwiped) {
            throw new com.unimatch.backend.exception.BadRequestException("이미 swipe한 유저입니다.");
        }

        SwipeType swipeType = SwipeType.valueOf(request.getType().toUpperCase());

        Swipe swipe = new Swipe();
        swipe.setFromUserId(request.getFromUserId());
        swipe.setToUserId(request.getToUserId());
        swipe.setType(swipeType);

        Swipe savedSwipe = swipeRepository.save(swipe);

        if (swipeType == SwipeType.LIKE) {
            boolean oppositeLikeExists = swipeRepository
                    .findByFromUserIdAndToUserIdAndType(
                            request.getToUserId(),
                            request.getFromUserId(),
                            SwipeType.LIKE
                    )
                    .isPresent();

            if (oppositeLikeExists) {
                Match match = new Match();
                match.setUser1Id(request.getFromUserId());
                match.setUser2Id(request.getToUserId());
                matchRepository.save(match);

                return new SwipeResponse(savedSwipe.getId(), "MATCH");
            }
        }

        return new SwipeResponse(savedSwipe.getId(), "OK");
    }
    public SwipeResponse swipeByToken(Long fromUserId, Long toUserId, String type) {
        if (fromUserId.equals(toUserId)) {
            throw new com.unimatch.backend.exception.BadRequestException("자기 자신에게 swipe할 수 없습니다.");
        }

        boolean alreadySwiped = swipeRepository
                .findByFromUserIdAndToUserId(fromUserId, toUserId)
                .isPresent();

        if (alreadySwiped) {
            throw new com.unimatch.backend.exception.BadRequestException("이미 swipe한 유저입니다.");
        }

        SwipeType swipeType = SwipeType.valueOf(type.toUpperCase());

        Swipe swipe = new Swipe();
        swipe.setFromUserId(fromUserId);
        swipe.setToUserId(toUserId);
        swipe.setType(swipeType);

        Swipe savedSwipe = swipeRepository.save(swipe);

        if (swipeType == SwipeType.LIKE) {
            boolean oppositeLikeExists = swipeRepository
                    .findByFromUserIdAndToUserIdAndType(
                            toUserId,
                            fromUserId,
                            SwipeType.LIKE
                    )
                    .isPresent();

            if (oppositeLikeExists) {
                Match match = new Match();
                match.setUser1Id(fromUserId);
                match.setUser2Id(toUserId);
                matchRepository.save(match);

                return new SwipeResponse(savedSwipe.getId(), "MATCH");
            }
        }

        return new SwipeResponse(savedSwipe.getId(), "OK");
    }
}