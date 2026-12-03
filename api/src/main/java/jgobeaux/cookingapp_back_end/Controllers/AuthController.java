package jgobeaux.cookingapp_back_end.Controllers;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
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
import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
public class AuthController {

    private  final AuthService authService;
    private final JwtUtils jwtUtils;

    @PreAuthorize("isAnonymous()")
    @PostMapping("/login")
    public ResponseEntity<UserTokenResponse> login
            (
                    @Valid @RequestBody LoginRequest request
            )
    {
        User user = authService.Login(request.username(), request.password());

        UserTokenResponse response = mapUser(user);

        log.info("User : {} logged with success", user.getUsername());

        return  ResponseEntity.ok(response);
    }

    @PreAuthorize("isAnonymous()")
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(
            @Valid @RequestBody RefreshTokenRequest request
    ) {
        if (!jwtUtils.validateRefreshToken(request.refreshToken())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or expired refresh token");
        }

        UserContext userContext = jwtUtils.getUser(request.refreshToken());

        User user = (User) authService.loadUserByUsername(userContext.username());

        String newAccessToken = jwtUtils.generateToken(user);

        return ResponseEntity.ok(new UserTokenResponse(
                UserResponse.fromEntity(user),
                newAccessToken,
                request.refreshToken()
        ));
    }

    @PreAuthorize("isAnonymous()")
    @PostMapping("/register")
    public  ResponseEntity<UserTokenResponse> register(
            @Valid @RequestBody RegisterRequest request
            )
    {
        User user = authService.Register(request.toEntity());
        UserTokenResponse response = mapUser(user);

        log.info("User : {} created a account with success", user.getUsername());


        return ResponseEntity.ok(response);
    }

    private UserTokenResponse mapUser(User user) {
        UserResponse userResponse = UserResponse.fromEntity(user);
        String token = jwtUtils.generateToken(user);
        String refreshToken = jwtUtils.generateRefreshToken(user);
        return new UserTokenResponse(userResponse, token, refreshToken);
    }

}
