package jgobeaux.cookingapp_back_end.services.auth;

import java.time.Instant;

public interface TokenBlacklistService {
    void revoke(String jti, Instant expiresAt);
    boolean isRevoked(String jti);
}
