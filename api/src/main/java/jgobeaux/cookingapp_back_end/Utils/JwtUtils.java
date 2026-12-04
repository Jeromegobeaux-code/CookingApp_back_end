package jgobeaux.cookingapp_back_end.Utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jgobeaux.cookingapp_back_end.Models.UserContext;
import jgobeaux.cookingapp_back_end.entities.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtils {

    private static final String TYPE_CLAIM = "type";
    private static final String ACCESS = "access";
    private static final String REFRESH = "refresh";

    private final SecretKey secretKey;
    private final JwtParser jwtParser;

    private final long accessTokenValidity;  // en secondes (ex : 900 = 15 minutes)
    private final long refreshTokenValidity; // en secondes (ex : 604800 = 7 jours)

    public JwtUtils(
            @Value("${jwt.secret}") String jwtSecret,
            @Value("${jwt.accessTokenValidity}") long accessTokenValidity,
            @Value("${jwt.refreshTokenValidity}") long refreshTokenValidity
    ) {
        this.accessTokenValidity = accessTokenValidity;
        this.refreshTokenValidity = refreshTokenValidity;

        this.secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
        this.jwtParser = Jwts.parser().verifyWith(secretKey).build();
    }

    public String generateToken(User user) {
        return buildToken(user, ACCESS, accessTokenValidity);
    }

    public String generateRefreshToken(User user) {
        return buildToken(user, REFRESH, refreshTokenValidity);
    }

    // Un builder neuf à chaque appel : JwtBuilder est mutable et n'est pas thread-safe,
    // on ne peut donc pas le partager entre requêtes.
    private String buildToken(User user, String type, long validitySeconds) {
        Date now = new Date();
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("id", user.getId())
                .claim("role", user.getUserRole().name())
                .claim(TYPE_CLAIM, type)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + validitySeconds * 1000))
                .signWith(secretKey)
                .compact();
    }

    /** Lève une JwtException si le token est invalide, falsifié ou expiré. */
    public Claims parseToken(String token) {
        return jwtParser.parseSignedClaims(token).getPayload();
    }

    public UserContext getUser(String token) {
        Claims claims = parseToken(token);
        Number id = claims.get("id", Number.class);
        return new UserContext(id.longValue(), claims.getSubject(), claims.get("role", String.class));
    }

    public boolean validateAccessToken(String token) {
        return isValid(token, ACCESS);
    }

    public boolean validateRefreshToken(String token) {
        return isValid(token, REFRESH);
    }

    // La signature et la date d'expiration sont déjà vérifiées par le parser.
    // On renvoie false (au lieu de laisser remonter une exception => 500) et on vérifie le type.
    private boolean isValid(String token, String expectedType) {
        try {
            return expectedType.equals(parseToken(token).get(TYPE_CLAIM, String.class));
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
