package jgobeaux.cookingapp_back_end.Utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Component
public class JwtUtils {

    public static final String ACCESS = "access";
    public static final String REFRESH = "refresh";


    private final SecretKey secretKey;
    private final JwtParser jwtParser;
    private final long accessTokenValidity;

    public JwtUtils(@Value("${jwt.secret}") String jwtSecret,
                    @Value("${jwt.access-token-validity}") long accessTokenValidity) {
        this.secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        this.jwtParser = Jwts.parser().verifyWith(secretKey).build();
        this.accessTokenValidity = accessTokenValidity;
    }

    public String generateAccessToken(User user) {
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("id", user.getId())
                .claim("role", user.getUserRole().name())
                .id(UUID.randomUUID().toString())
                .claim("type", ACCESS)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + accessTokenValidity * 1000))
                .signWith(secretKey, Jwts.SIG.HS256)
                .compact();
    }

    public String generateRefreshToken(User user, String jti, Instant expiresAt) {
        return Jwts.builder()                              // un builder neuf à chaque token
                .subject(user.getUsername())
                .id(jti)                                   // claim jti : clé de la ligne en base
                .claim("type", REFRESH)
                .issuedAt(new Date())
                .expiration(Date.from(expiresAt))
                .signWith(secretKey)
                .compact();
    }


    public Optional<Claims> parseIfValid(String token, String expectedType) {
        try {
            Claims claims = jwtParser.parseSignedClaims(token).getPayload();
            return expectedType.equals(claims.get("type", String.class)) ? Optional.of(claims) : Optional.empty();
        } catch (JwtException | IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public static String extractBearer(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            return null;
        }
        return authorizationHeader.substring(7).trim();
    }

    public Instant getExpiration(String accessToken) {

        return jwtParser.parseSignedClaims(accessToken)
                .getPayload()
                .getExpiration()      // java.util.Date (claim "exp")
                .toInstant();
    }

    public String getJti(String accessToken) {
        return jwtParser.parseSignedClaims(accessToken)
                .getPayload()
                .getId();             // claim "jti"
    }

}
