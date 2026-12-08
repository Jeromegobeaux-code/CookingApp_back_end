package jgobeaux.cookingapp_back_end.Models.Responses.Auth;

public record AuthResponse(
        UserResponse userResponse, String accessToken) {
}