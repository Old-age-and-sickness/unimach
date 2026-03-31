package com.unimatch.backend.controller;

import com.unimatch.backend.domain.Match;
import com.unimatch.backend.dto.MatchResponse;
import com.unimatch.backend.service.MatchService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/matches")
public class MatchController {

    private final MatchService matchService;
    private final com.unimatch.backend.repository.MatchRepository matchRepository;

    public MatchController(MatchService matchService,
                           com.unimatch.backend.repository.MatchRepository matchRepository) {
        this.matchService = matchService;
        this.matchRepository = matchRepository;
    }

    @GetMapping
    public List<MatchResponse> getMyMatches(@RequestParam Long userId) {
        return matchService.getMyMatches(userId);
    }

    @GetMapping("/all")
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    @GetMapping("/me")
    public List<MatchResponse> getMyMatchesFromToken(HttpServletRequest request) {
        Object userIdObj = request.getAttribute("userId");

        if (userIdObj == null) {
            throw new RuntimeException("로그인이 필요합니다.");
        }

        Long userId = (Long) userIdObj;
        return matchService.getMyMatches(userId);
    }
}