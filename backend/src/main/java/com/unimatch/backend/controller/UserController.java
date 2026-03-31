package com.unimatch.backend.controller;

import com.unimatch.backend.config.JwtUtil;
import com.unimatch.backend.dto.MyProfileResponse;
import com.unimatch.backend.dto.MyProfileUpdateRequest;
import com.unimatch.backend.dto.UserSignupRequest;
import com.unimatch.backend.exception.UnauthorizedException;
import com.unimatch.backend.repository.BlockRepository;
import com.unimatch.backend.service.FileStorageService;
import com.unimatch.backend.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final BlockRepository blockRepository;
    private final JwtUtil jwtUtil;
    private final FileStorageService fileStorageService;

    public UserController(UserService userService,
                          BlockRepository blockRepository,
                          JwtUtil jwtUtil,
                          FileStorageService fileStorageService) {
        this.userService = userService;
        this.blockRepository = blockRepository;
        this.jwtUtil = jwtUtil;
        this.fileStorageService = fileStorageService;
    }

    @PostMapping("/signup")
    public Object signup(@RequestBody UserSignupRequest request) {
        return userService.signup(request);
    }

    @GetMapping("/me")
    public MyProfileResponse getMyProfile(HttpServletRequest httpServletRequest) {
        Object userIdObj = httpServletRequest.getAttribute("userId");

        if (userIdObj == null) {
            throw new UnauthorizedException("로그인이 필요합니다.");
        }

        Long userId = (Long) userIdObj;
        return userService.getMyProfile(userId);
    }

    @PutMapping("/me")
    public MyProfileResponse updateMyProfile(@RequestBody MyProfileUpdateRequest request,
                                             HttpServletRequest httpServletRequest) {
        Object userIdObj = httpServletRequest.getAttribute("userId");

        if (userIdObj == null) {
            throw new UnauthorizedException("로그인이 필요합니다.");
        }

        Long userId = (Long) userIdObj;
        return userService.updateMyProfile(userId, request);
    }

    @GetMapping("/{targetUserId}")
    public Object getUserProfile(@PathVariable Long targetUserId,
                                 HttpServletRequest httpServletRequest) {
        Object userIdObj = httpServletRequest.getAttribute("userId");

        if (userIdObj == null) {
            throw new UnauthorizedException("로그인이 필요합니다.");
        }

        Long loginUserId = (Long) userIdObj;
        return userService.getUserProfile(loginUserId, targetUserId, blockRepository);
    }

    @PostMapping("/me/profile-image")
    public String uploadProfileImage(@RequestParam("file") MultipartFile file,
                                     @RequestHeader("Authorization") String authorizationHeader) throws Exception {

        String token = authorizationHeader.startsWith("Bearer ")
                ? authorizationHeader.substring(7)
                : authorizationHeader;

        Long userId = jwtUtil.getUserIdFromToken(token);

        String imageUrl = fileStorageService.saveProfileImage(file);
        userService.updateProfileImage(userId, imageUrl);

        return imageUrl;
    }
}