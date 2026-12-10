package jgobeaux.cookingapp_back_end.Controllers;

import jakarta.validation.Valid;
import jgobeaux.cookingapp_back_end.Models.Requests.Auth.LoginRequest;
import jgobeaux.cookingapp_back_end.Models.Requests.Auth.RegisterRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.Auth.UserResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.Auth.AuthResponse;
import jgobeaux.cookingapp_back_end.Utils.JwtUtils;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.exceptions.authExceptions.InvalidRefreshTokenException;
import jgobeaux.cookingapp_back_end.models.AuthTokens;
import jgobeaux.cookingapp_back_end.services.auth.AuthService;
import jgobeaux.cookingapp_back_end.services.auth.RefreshTokenService;
import jgobeaux.cookingapp_back_end.services.auth.TokenBlacklistService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private static final String REFRESH_COOKIE = "refresh_token";

    private final AuthService authService;
    private final JwtUtils jwtUtils;
    private final RefreshTokenService refreshTokenService;
    private final TokenBlacklistService tokenBlacklistService;

    @Value("${jwt.refresh-token-validity}")
    private long refreshTokenValidity;

    @PreAuthorize("isAnonymous()")
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return openSession(authService.Register(request.toEntity()));
    }

    @PreAuthorize("isAnonymous()")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        User user = authService.Login(request.username(), request.password());
        log.info("Connexion réussie : {}", user.getUsername());
        return openSession(user);
    }

    @PreAuthorize("isAnonymous()")
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(
            @CookieValue(name = REFRESH_COOKIE, required = false) String refreshToken) {
        if (refreshToken == null) {
            throw new InvalidRefreshTokenException();
        }
        AuthTokens tokens = refreshTokenService.rotate(refreshToken);
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, refreshCookie(tokens.refreshToken(), refreshTokenValidity).toString())
                .body(new AuthResponse(UserResponse.fromEntity(tokens.user()), tokens.accessToken()));
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
                                       @CookieValue(name = REFRESH_COOKIE, required = false) String refreshToken) {
        String accessToken = JwtUtils.extractBearer(authorization);
        tokenBlacklistService.revoke(jwtUtils.getJti(accessToken), jwtUtils.getExpiration(accessToken));
        if (refreshToken != null) {
            refreshTokenService.revoke(refreshToken);                                    // le refresh token
        }
        return ResponseEntity.noContent()
                .header(HttpHeaders.SET_COOKIE, refreshCookie("", 0).toString())  // Max-Age=0 : le navigateur l'efface
                .build();
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(UserResponse.fromEntity(user));
    }

    /** Login et inscription : access token dans le JSON, refresh token dans le cookie. */
    private ResponseEntity<AuthResponse> openSession(User user) {
        String refreshToken = refreshTokenService.create(user);
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, refreshCookie(refreshToken, refreshTokenValidity).toString())
                .body(new AuthResponse(UserResponse.fromEntity(user), jwtUtils.generateAccessToken(user)));
    }

    private ResponseCookie refreshCookie(String value, long maxAgeSeconds) {
        return ResponseCookie.from(REFRESH_COOKIE, value)
                .httpOnly(true)                 // illisible par JavaScript
                .secure(true)                   // HTTPS uniquement
                .sameSite("Strict")             // pas envoyé quand la requête vient d'un autre site
                .path("/auth")                  // envoyé uniquement aux routes /auth/**
                .maxAge(maxAgeSeconds)          // 7 jours : survit à la fermeture du navigateur
                .build();
    }
}
