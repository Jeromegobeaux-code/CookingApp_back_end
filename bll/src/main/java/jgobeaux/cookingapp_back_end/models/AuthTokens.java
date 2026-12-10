package jgobeaux.cookingapp_back_end.models;

import jgobeaux.cookingapp_back_end.entities.auth.User;

public record AuthTokens(User user, String accessToken, String refreshToken) {
}
