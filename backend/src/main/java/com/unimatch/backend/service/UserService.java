package com.unimatch.backend.service;

import com.unimatch.backend.domain.User;
import com.unimatch.backend.dto.UserSignupRequest;
import com.unimatch.backend.exception.NotFoundException;
import com.unimatch.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User signup(UserSignupRequest request) {
        User user = new User();
        user.setNickname(request.getNickname());
        user.setUniversity(request.getUniversity());
        user.setGender(request.getGender());
        user.setBirthYear(request.getBirthYear());
        user.setBio(request.getBio());
        user.setVerified(false);
        user.setProfileImageUrl(request.getProfileImageUrl());
        user.setSuspended(false);
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getVerifiedUsers() {
        return userRepository.findByVerifiedTrue();
    }
    public com.unimatch.backend.dto.MyProfileResponse getMyProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new com.unimatch.backend.exception.NotFoundException("유저를 찾을 수 없습니다."));

        return new com.unimatch.backend.dto.MyProfileResponse(
                user.getId(),
                user.getNickname(),
                user.getUniversity(),
                user.getVerified(),
                user.getGender(),
                user.getBirthYear(),
                user.getBio(),
                user.getProfileImageUrl()
        );
    }

    public com.unimatch.backend.dto.MyProfileResponse updateMyProfile(
            Long userId,
            com.unimatch.backend.dto.MyProfileUpdateRequest request
    ) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new com.unimatch.backend.exception.NotFoundException("유저를 찾을 수 없습니다."));

        user.setNickname(request.getNickname());
        user.setUniversity(request.getUniversity());
        user.setGender(request.getGender());
        user.setBirthYear(request.getBirthYear());
        user.setBio(request.getBio());
        user.setProfileImageUrl(request.getProfileImageUrl());
        User saved = userRepository.save(user);

        return new com.unimatch.backend.dto.MyProfileResponse(
                saved.getId(),
                saved.getNickname(),
                saved.getUniversity(),
                saved.getVerified(),
                saved.getGender(),
                saved.getBirthYear(),
                saved.getBio(),
                saved.getProfileImageUrl()
        );
    }
    public com.unimatch.backend.dto.UserProfileResponse getUserProfile(
            Long loginUserId,
            Long targetUserId,
            com.unimatch.backend.repository.BlockRepository blockRepository
    ) {
        if (loginUserId.equals(targetUserId)) {
            throw new com.unimatch.backend.exception.BadRequestException("자기 자신의 상세 프로필은 이 API로 조회할 수 없습니다.");
        }

        boolean blockedBetween = blockRepository
                .existsByBlockerUserIdAndBlockedUserIdOrBlockedUserIdAndBlockerUserId(
                        loginUserId, targetUserId,
                        loginUserId, targetUserId
                );

        if (blockedBetween) {
            throw new com.unimatch.backend.exception.BadRequestException("차단된 유저의 프로필은 조회할 수 없습니다.");
        }

        User user = userRepository.findById(targetUserId)
                .orElseThrow(() -> new com.unimatch.backend.exception.NotFoundException("유저를 찾을 수 없습니다."));

        return new com.unimatch.backend.dto.UserProfileResponse(
                user.getId(),
                user.getNickname(),
                user.getUniversity(),
                user.getGender(),
                user.getBirthYear(),
                user.getBio(),
                user.getVerified(),
                user.getProfileImageUrl()
        );
    }
    public void updateProfileImage(Long userId, String imageUrl) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("유저 없음"));

        user.setProfileImageUrl(imageUrl);

        userRepository.save(user);
    }
}