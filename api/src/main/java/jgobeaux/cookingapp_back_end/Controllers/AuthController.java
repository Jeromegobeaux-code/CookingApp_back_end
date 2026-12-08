package jgobeaux.cookingapp_back_end.Controllers;

import jakarta.validation.Valid;
import jgobeaux.cookingapp_back_end.Models.Requests.Auth.LoginRequest;
import jgobeaux.cookingapp_back_end.Models.Requests.Auth.RefreshTokenRequest;
import jgobeaux.cookingapp_back_end.Models.Requests.Auth.RegisterRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.Auth.UserResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.Auth.AuthResponse;
import jgobeaux.cookingapp_back_end.Models.UserContext;
import jgobeaux.cookingapp_back_end.Utils.JwtUtils;
import jgobeaux.cookingapp_back_end.entities.User;
import jgobeaux.cookingapp_back_end.services.AuthService;
import jgobeaux.cookingapp_back_end.services.TokenBlacklistService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtUtils jwtUtils;
    private final TokenBlacklistService tokenBlacklistService;


    @PreAuthorize("isAnonymous()")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {

        log.debug("Login request: {}", request.username());

        User user = authService.Login(request.username(), request.password());

        log.info("User : {} logged with success", user.getUsername());

        return ResponseEntity.ok(mapUser(user));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(UserResponse.fromEntity(user));
    }


    @PreAuthorize("isAnonymous()")
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {

        log.debug("Register request: {}", request.toString());

        User user = authService.Register(request.toEntity());

        log.info("User : {} created a account with success", user.getUsername());

        return ResponseEntity.ok(mapUser(user));
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        jwtUtils.parseIfValid(JwtUtils.extractBearer(authorization), JwtUtils.ACCESS)
                .ifPresent(claims -> tokenBlacklistService.revoke(claims.getId(), claims.getExpiration().toInstant()));
        return ResponseEntity.noContent().build();     // 204
    }

    private AuthResponse mapUser(User user) {
        return new AuthResponse(
                UserResponse.fromEntity(user),
                jwtUtils.generateAccessToken(user)
        );
    }
}
