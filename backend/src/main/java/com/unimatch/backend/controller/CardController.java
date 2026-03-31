package com.unimatch.backend.controller;

import com.unimatch.backend.dto.CardResponse;
import com.unimatch.backend.service.CardService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping
    public List<CardResponse> getCards(@RequestParam Long userId) {
        return cardService.getCandidateCards(userId);
    }

    @GetMapping("/me")
    public List<CardResponse> getMyCards(HttpServletRequest request) {
        Object userIdObj = request.getAttribute("userId");

        if (userIdObj == null) {
            throw new com.unimatch.backend.exception.UnauthorizedException("로그인이 필요합니다.");
        }
        Long userId = (Long) userIdObj;
        return cardService.getCandidateCards(userId);
    }
}