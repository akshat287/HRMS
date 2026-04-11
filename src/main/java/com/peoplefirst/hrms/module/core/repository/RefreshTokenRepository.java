package com.peoplefirst.hrms.module.core.repository;

import com.peoplefirst.hrms.module.core.entity.RefreshToken;
import com.peoplefirst.hrms.module.core.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    
    // Optional: Helpful method to delete a user's old token when they log in again
    @Modifying
    void deleteByUser(User user); 
}