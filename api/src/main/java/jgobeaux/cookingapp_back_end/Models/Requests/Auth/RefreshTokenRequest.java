package jgobeaux.cookingapp_back_end.Models.Requests.Auth;

import jakarta.validation.constraints.NotBlank;

public record RefreshTokenRequest(
        @NotBlank(message = "Refresh token is required")
       String refreshToken
) {
}
