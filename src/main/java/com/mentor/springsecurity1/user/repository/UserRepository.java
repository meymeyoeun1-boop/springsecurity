package com.mentor.springsecurity1.user.repository;


import com.mentor.springsecurity1.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

    User getReferenceById(Long userId);

    User getReferenceById(UUID userId);
}
