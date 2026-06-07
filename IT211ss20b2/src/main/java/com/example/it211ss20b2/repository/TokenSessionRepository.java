package com.example.it211ss20b2.repository;

import com.example.it211ss20b2.entity.TokenSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenSessionRepository
        extends JpaRepository<TokenSession, Long> {

    Optional<TokenSession> findByRefreshTokenValue(String token);

    List<TokenSession>
    findByAccountIdAndIsRevokedFalseAndIsExpiredFalse(Long id);
}