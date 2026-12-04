package jgobeaux.cookingapp_back_end.Controllers;

import jakarta.validation.Valid;
import jgobeaux.cookingapp_back_end.Models.Requests.Auth.LoginRequest;
import jgobeaux.cookingapp_back_end.Models.Requests.Auth.RefreshTokenRequest;
import jgobeaux.cookingapp_back_end.Models.Requests.Auth.RegisterRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.Auth.UserResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.Auth.UserTokenResponse;
import jgobeaux.cookingapp_back_end.Models.UserContext;
import jgobeaux.cookingapp_back_end.Utils.JwtUtils;
import jgobeaux.cookingapp_back_end.entities.User;
import jgobeaux.cookingapp_back_end.services.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody; // <-- celui de Spring, PAS celui de Swagger
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<UserTokenResponse> login(@Valid @RequestBody LoginRequest request) {
        log.debug("Login request: {}", request.username());
        User user = authService.Login(request.username(), request.password());
        log.info("User : {} logged with success", user.getUsername());
        return ResponseEntity.ok(mapUser(user));
    }

    @PostMapping("/refresh")
    public ResponseEntity<UserTokenResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        if (!jwtUtils.validateRefreshToken(request.refreshToken())) {
            throw new BadCredentialsException("Invalid or expired refresh token");
        }

        UserContext userContext = jwtUtils.getUser(request.refreshToken());
        User user = (User) authService.loadUserByUsername(userContext.username());

        return ResponseEntity.ok(new UserTokenResponse(
                UserResponse.fromEntity(user),
                jwtUtils.generateToken(user),
                request.refreshToken()
        ));
    }

    @PostMapping("/register")
    public ResponseEntity<UserTokenResponse> register(@Valid @RequestBody RegisterRequest request) {
        log.debug("Register request: {}", request.toString());
        User user = authService.Register(request.toEntity());
        log.info("User : {} created a account with success", user.getUsername());
        return ResponseEntity.ok(mapUser(user));
    }

    private UserTokenResponse mapUser(User user) {
        return new UserTokenResponse(
                UserResponse.fromEntity(user),
                jwtUtils.generateToken(user),
                jwtUtils.generateRefreshToken(user)
        );
    }
}
