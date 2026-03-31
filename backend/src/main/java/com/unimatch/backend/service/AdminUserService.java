package com.unimatch.backend.service;

import com.unimatch.backend.domain.User;
import com.unimatch.backend.exception.NotFoundException;
import com.unimatch.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminUserService {

    private final UserRepository userRepository;

    public AdminUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User suspendUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("유저를 찾을 수 없습니다."));

        user.setSuspended(true);
        return userRepository.save(user);
    }

    public User unsuspendUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("유저를 찾을 수 없습니다."));

        user.setSuspended(false);
        return userRepository.save(user);
    }
}