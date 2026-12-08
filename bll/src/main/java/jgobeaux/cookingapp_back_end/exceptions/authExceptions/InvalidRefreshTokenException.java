package jgobeaux.cookingapp_back_end.exceptions.authExceptions;

import org.springframework.http.HttpStatus;

public class InvalidRefreshTokenException extends authException {
    public InvalidRefreshTokenException() {
        super(HttpStatus.UNAUTHORIZED,"Invalid or expired refresh token");
    }
}
