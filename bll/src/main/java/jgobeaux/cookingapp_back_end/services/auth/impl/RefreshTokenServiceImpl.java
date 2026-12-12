package jgobeaux.cookingapp_back_end.services.auth.impl;

import io.jsonwebtoken.Claims;
import org.springframework.transaction.annotation.Transactional;
import jgobeaux.cookingapp_back_end.Utils.JwtUtils;
import jgobeaux.cookingapp_back_end.entities.auth.RefreshToken;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.exceptions.authExceptions.InvalidRefreshTokenException;
import jgobeaux.cookingapp_back_end.models.AuthTokens;
import jgobeaux.cookingapp_back_end.repositories.auth.RefreshTokenRepository;
import jgobeaux.cookingapp_back_end.repositories.auth.UserRepository;
import jgobeaux.cookingapp_back_end.services.auth.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;

    @Value("${jwt.refresh-token-validity}")
    private long refreshTokenValidity;

    /** Crée un refresh token, l'enregistre et le renvoie. */
    @Override
    @Transactional
    public String create(User user) {
        String jti = UUID.randomUUID().toString();
        Instant expiresAt = Instant.now().plusSeconds(refreshTokenValidity);
        refreshTokenRepository.save(new RefreshToken(jti, user, expiresAt));
        return jwtUtils.generateRefreshToken(user, jti, expiresAt);
    }

    /** Rotation : l'ancien refresh token est consommé, une nouvelle paire est émise. */
    @Override
    @Transactional(noRollbackFor = InvalidRefreshTokenException.class)
    public AuthTokens rotate(String refreshToken) {
        Claims claims = jwtUtils.parseIfValid(refreshToken, JwtUtils.REFRESH)
                .orElseThrow(InvalidRefreshTokenException::new);

        RefreshToken stored = refreshTokenRepository.findByJti(claims.getId()).orElse(null);
        if (stored == null) {

            userRepository.findByUsername(claims.getSubject()).ifPresent(refreshTokenRepository::deleteByUser);
            throw new InvalidRefreshTokenException();
        }

        User user = stored.getUser();
        refreshTokenRepository.delete(stored);
        return new AuthTokens(user, jwtUtils.generateAccessToken(user), create(user));
    }

    @Override
    @Transactional
    public void revoke(String refreshToken) {
        jwtUtils.parseIfValid(refreshToken, JwtUtils.REFRESH)
                .flatMap(claims -> refreshTokenRepository.findByJti(claims.getId()))
                .ifPresent(refreshTokenRepository::delete);
    }

    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void purgeExpired() {
        refreshTokenRepository.deleteByExpiresAtBefore(Instant.now());
    }

}
