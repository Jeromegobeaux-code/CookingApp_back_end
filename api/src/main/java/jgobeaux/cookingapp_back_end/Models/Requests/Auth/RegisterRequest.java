package jgobeaux.cookingapp_back_end.Models.Requests.Auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jgobeaux.cookingapp_back_end.entities.User;

public record RegisterRequest(
        @NotBlank(message = "Username is required")
        @Size(max = 200) String username,

        // BCrypt ne prend en compte que les 72 premiers octets
        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 72, message = "Password must contain between 8 and 72 characters") String password,

        @NotBlank(message = "Email is required")
        @Email(message = "Email is invalid")
        @Size(max = 200) String email
) {

    public User toEntity() {
        return new User(username, password, email);
    }
}
