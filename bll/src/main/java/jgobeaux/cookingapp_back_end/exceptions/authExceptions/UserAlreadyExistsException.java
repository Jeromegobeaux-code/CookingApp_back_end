package jgobeaux.cookingapp_back_end.exceptions.authExceptions;

import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;

public class UserAlreadyExistsException extends authException {
    public UserAlreadyExistsException(String whatAlreadyExists) {
        super(HttpStatus.CONFLICT, new HashMap<>(Map.of(whatAlreadyExists, whatAlreadyExists + "already in use")));
    }
}
