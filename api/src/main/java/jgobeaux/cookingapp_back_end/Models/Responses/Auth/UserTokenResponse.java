package jgobeaux.cookingapp_back_end.Models.Responses.Auth;

public record UserTokenResponse(
        UserResponse user,
        String accessToken,
        String refreshToken) {
}