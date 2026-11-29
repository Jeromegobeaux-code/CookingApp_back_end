package jgobeaux.cookingapp_back_end.Models.Requests.Auth;

import jgobeaux.cookingapp_back_end.entities.User;

public record RegisterRequest(
        String username,
        String password,
        String email
) {

    public User toEntity()
    {
        return  new User(username, password, email);
    }

}
