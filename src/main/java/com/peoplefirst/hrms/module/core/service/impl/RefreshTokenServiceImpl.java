package com.peoplefirst.hrms.module.core.service.impl;

import com.peoplefirst.hrms.module.core.entity.RefreshToken;
import com.peoplefirst.hrms.module.core.entity.User;
import com.peoplefirst.hrms.module.core.repository.RefreshTokenRepository;
import com.peoplefirst.hrms.module.core.repository.UserRepository;
import com.peoplefirst.hrms.module.core.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;

    // 7 days in milliseconds: 7 * 24 * 60 * 60 * 1000
    private static final long REFRESH_TOKEN_EXPIRATION_MS = 600000;

    @Override
    @Transactional
    public RefreshToken createRefreshToken(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // Best Practice: Delete any old, lingering refresh tokens for this user before giving them a new one
        refreshTokenRepository.deleteByUser(user);

        refreshTokenRepository.flush();

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        
        // 🚨 Generate a random, secure string
        refreshToken.setToken(UUID.randomUUID().toString());
        
        // 🚨 Set the expiration to exactly 7 days from right now
        refreshToken.setExpiryDate(Instant.now().plusMillis(REFRESH_TOKEN_EXPIRATION_MS));

        return refreshTokenRepository.save(refreshToken);
    }

    @Override
    public RefreshToken verifyExpiration(RefreshToken token) {
        // If the current time is AFTER the token's expiry date...
        if (token.getExpiryDate().compareTo(Instant.now()) < 0) {
            refreshTokenRepository.delete(token); // Delete it from the database
            throw new RuntimeException("Refresh token was expired. Please make a new signin request.");
        }
        return token;
    }

    @Override
    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }
}