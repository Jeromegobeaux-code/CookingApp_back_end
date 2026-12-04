package jgobeaux.cookingapp_back_end.exceptions.authExceptions;

import org.springframework.http.HttpStatus;

public class UserNotFoundException extends authException {
    public UserNotFoundException() {
        super(HttpStatus.NOT_FOUND,"User not found");
    }

    public UserNotFoundException(String body)
    {
        super(HttpStatus.NOT_FOUND,body);
    }
}
