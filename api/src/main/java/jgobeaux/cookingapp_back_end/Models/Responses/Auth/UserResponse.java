package jgobeaux.cookingapp_back_end.Models.Responses.Auth;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.enums.UserRole;

public record UserResponse(
    Long id,
    String username,
    String email,
    UserRole role
) {

    public static UserResponse fromEntity(User user)
    {
        return  new UserResponse
                (
                   user.getId(),
                   user.getUsername(),
                   user.getMail(),
                   user.getUserRole()
                );
    }

}
