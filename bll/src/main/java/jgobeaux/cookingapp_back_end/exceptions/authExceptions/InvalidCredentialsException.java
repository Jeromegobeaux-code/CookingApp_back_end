package jgobeaux.cookingapp_back_end.exceptions.authExceptions;

import org.springframework.http.HttpStatus;

public class InvalidCredentialsException extends authException {
    public InvalidCredentialsException() {
        super(HttpStatus.BAD_REQUEST,"Invalid Username or Password");
    }

    public InvalidCredentialsException(String body) {
        super(HttpStatus.UNAUTHORIZED, "Invalid Username or Password");
    }
}
