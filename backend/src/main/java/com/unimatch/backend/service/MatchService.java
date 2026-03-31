package com.unimatch.backend.service;

import com.unimatch.backend.domain.Match;
import com.unimatch.backend.domain.User;
import com.unimatch.backend.dto.MatchResponse;
import com.unimatch.backend.repository.MatchRepository;
import com.unimatch.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MatchService {

    private final MatchRepository matchRepository;
    private final UserRepository userRepository;

    public MatchService(MatchRepository matchRepository, UserRepository userRepository) {
        this.matchRepository = matchRepository;
        this.userRepository = userRepository;
    }

    public List<MatchResponse> getMyMatches(Long userId) {
        List<Match> matches = matchRepository.findByUser1IdOrUser2Id(userId, userId);
        List<MatchResponse> result = new ArrayList<>();

        for (Match match : matches) {
            Long otherUserId;

            if (match.getUser1Id().equals(userId)) {
                otherUserId = match.getUser2Id();
            } else {
                otherUserId = match.getUser1Id();
            }

            Optional<User> otherUserOptional = userRepository.findById(otherUserId);

            if (otherUserOptional.isEmpty()) {
                continue;
            }

            User otherUser = otherUserOptional.get();

            MatchResponse response = new MatchResponse(
                    match.getId(),
                    otherUser.getId(),
                    otherUser.getNickname(),
                    otherUser.getUniversity(),
                    otherUser.getGender(),
                    otherUser.getBirthYear(),
                    otherUser.getBio()
            );

            result.add(response);
        }

        return result;
    }
}