package jgobeaux.cookingapp_back_end.services.auth;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.models.AuthTokens;

public interface RefreshTokenService {

    String create(User user);

    AuthTokens rotate(String refreshToken);

    void revoke(String refreshToken);

}
