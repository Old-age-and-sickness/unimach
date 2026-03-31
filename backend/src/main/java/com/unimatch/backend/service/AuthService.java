package com.unimatch.backend.service;

import com.unimatch.backend.config.JwtUtil;
import com.unimatch.backend.domain.User;
import com.unimatch.backend.dto.LoginRequest;
import com.unimatch.backend.dto.LoginResponse;
import com.unimatch.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByNicknameAndBirthYear(
                        request.getNickname(),
                        request.getBirthYear()
                )
                .orElseThrow(() -> new com.unimatch.backend.exception.NotFoundException("일치하는 유저가 없습니다."));
        if (user.getSuspended()) {
            throw new com.unimatch.backend.exception.BadRequestException("정지된 계정입니다.");
        }
        String token = jwtUtil.createToken(user.getId(), user.getNickname());

        return new LoginResponse(
                user.getId(),
                user.getNickname(),
                token
        );
    }

}