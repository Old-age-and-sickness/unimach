package com.unimatch.backend.repository;

import com.unimatch.backend.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByVerifiedTrue();

    List<User> findByVerifiedTrueAndIdNot(Long userId);

    List<User> findByVerifiedTrueAndIdNotAndIdNotIn(Long userId, List<Long> excludedIds);

    Optional<User> findByNicknameAndBirthYear(String nickname, Integer birthYear);
    List<User> findByVerifiedTrueAndSuspendedFalseAndIdNot(Long userId);

    List<User> findByVerifiedTrueAndSuspendedFalseAndIdNotAndIdNotIn(Long userId, List<Long> excludedIds);
}