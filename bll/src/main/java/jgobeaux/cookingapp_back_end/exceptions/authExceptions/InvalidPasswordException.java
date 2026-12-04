package jgobeaux.cookingapp_back_end.exceptions.authExceptions;

import org.springframework.http.HttpStatus;

public class InvalidPasswordException extends authException {
    public InvalidPasswordException() {
        super(HttpStatus.BAD_REQUEST,"Invalid Password");
    }

    public InvalidPasswordException(String body) {
        super(HttpStatus.BAD_REQUEST,body);
    }
}
