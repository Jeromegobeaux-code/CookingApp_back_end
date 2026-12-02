package jgobeaux.cookingapp_back_end.Utils;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jgobeaux.cookingapp_back_end.Models.UserContext;
import jgobeaux.cookingapp_back_end.entities.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.Key;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;


@Component
public class JwtUtils {

    private final JwtBuilder jwtBuilder;
    private final JwtParser jwtParser;

    private final long accessTokenValidity; //- 15 minutes
    private final long refreshTokenValidity; //- 7 days

    public JwtUtils(
            @Value("${jwt.secret}") String jwtSecret,
            @Value("${jwt.accessTokenValidity}") long accessTokenValidity,
            @Value("${jwt.refreshTokenValidity}") long refreshTokenValidity
    ) {
        this.accessTokenValidity = accessTokenValidity;
        this.refreshTokenValidity = refreshTokenValidity;

        SecretKey secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes());

        jwtBuilder = Jwts.builder().signWith(secretKey);
        jwtParser = Jwts.parser().verifyWith(secretKey).build();
    }

    public String generateToken(User user) {

        return jwtBuilder
                .subject(user.getUsername())
                .claim("id", user.getId())
                .claim("role", user.getUserRole().name())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + accessTokenValidity * 1000))
                .compact();
    }

    public Claims parseToken(String token) {
        return jwtParser.parseSignedClaims(token).getPayload();
    }

    public String getUsername(String token) {
        return parseToken(token).getSubject();
    }

    public Integer getId(String token) {
        return parseToken(token).get("id", Integer.class);
    }

    public String getRole(String token) {
        return parseToken(token).get("role", String.class);
    }

    public UserContext getUser(String token) {
        return new UserContext(getId(token), getUsername(token), getRole(token));
    }

    public boolean validateToken(String token) {
        Claims claims = parseToken(token);
        Date now = new Date();
        return now.after(claims.getIssuedAt()) && now.before(claims.getExpiration());
    }

    public String generateRefreshToken(User user) {
        return jwtBuilder
                .subject(user.getUsername())
                .claim("id", user.getId())
                .claim("role", user.getUserRole().name())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + refreshTokenValidity * 1000))
                .compact();
    }

    public boolean validateRefreshToken(String token) {
        return validateToken(token);
    }

}