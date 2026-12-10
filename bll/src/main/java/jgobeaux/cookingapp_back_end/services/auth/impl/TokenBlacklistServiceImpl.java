package jgobeaux.cookingapp_back_end.services.auth.impl;

import jgobeaux.cookingapp_back_end.services.auth.TokenBlacklistService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenBlacklistServiceImpl implements TokenBlacklistService {

    private final Map<String, Instant> revokedTokens = new ConcurrentHashMap<>();

    @Override
    public void revoke(String jti, Instant expiresAt) {
        purgeExpired();
        revokedTokens.put(jti, expiresAt);
    }

    @Override
    public boolean isRevoked(String jti) {
        return revokedTokens.containsKey(jti);
    }

    private void purgeExpired() {
        Instant now = Instant.now();
        revokedTokens.values().removeIf(expiresAt -> !expiresAt.isAfter(now));
    }

}
