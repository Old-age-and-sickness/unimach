package com.unimatch.backend.controller;

import com.unimatch.backend.domain.Swipe;
import com.unimatch.backend.dto.SwipeRequest;
import com.unimatch.backend.dto.SwipeResponse;
import com.unimatch.backend.repository.SwipeRepository;
import com.unimatch.backend.service.SwipeService;
import org.springframework.web.bind.annotation.*;
import com.unimatch.backend.dto.SwipeByTokenRequest;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/swipes")
public class SwipeController {

    private final SwipeService swipeService;
    private final SwipeRepository swipeRepository;

    public SwipeController(SwipeService swipeService, SwipeRepository swipeRepository) {
        this.swipeService = swipeService;
        this.swipeRepository = swipeRepository;
    }

    @PostMapping
    public SwipeResponse swipe(@RequestBody SwipeRequest request) {
        return swipeService.swipe(request);
    }

    @GetMapping
    public List<Swipe> getAllSwipes() {
        return swipeRepository.findAll();
    }
    @PostMapping("/me")
    public SwipeResponse swipeByToken(@RequestBody SwipeByTokenRequest request,
                                      HttpServletRequest httpServletRequest) {
        Object userIdObj = httpServletRequest.getAttribute("userId");

        if (userIdObj == null) {
            throw new RuntimeException("로그인이 필요합니다.");
        }

        Long userId = (Long) userIdObj;

        return swipeService.swipeByToken(
                userId,
                request.getToUserId(),
                request.getType()
        );
    }
}