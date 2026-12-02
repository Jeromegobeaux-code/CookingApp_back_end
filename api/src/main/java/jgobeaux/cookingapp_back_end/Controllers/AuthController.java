package jgobeaux.cookingapp_back_end.Controllers;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import jgobeaux.cookingapp_back_end.Models.Requests.Auth.RegisterRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.Auth.UserResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.Auth.UserTokenResponse;
import jgobeaux.cookingapp_back_end.Utils.JwtUtils;
import jgobeaux.cookingapp_back_end.entities.User;
import jgobeaux.cookingapp_back_end.services.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private  final AuthService authService;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<Void> login()
    {
        return  ResponseEntity.ok().build();
    }

    @PostMapping
    public  ResponseEntity<Void> logout()
    {
        return ResponseEntity.ok().build();

    }

    @PostMapping("/register")
    public  ResponseEntity<Void> register(
            @Valid @RequestBody RegisterRequest request
            )
    {
        User user = authService.Register(request.toEntity());
        String token = jwtUtils.generateToken(user);


        return ResponseEntity.ok().build();
    }

    private UserTokenResponse mapUser(User user) {
        UserResponse userResponse = UserResponse.fromEntity(user);
        String token = jwtUtils.generateToken(user);
        String refreshToken = jwtUtils.generateRefreshToken(user);
        return new UserTokenResponse(userResponse, token, refreshToken);
    }

}
