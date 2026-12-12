package jgobeaux.cookingapp_back_end.exceptions.RecipeExceptions;

import org.springframework.http.HttpStatus;

public class UnknownReferenceException extends RecipeException {
    public UnknownReferenceException(String message) {
        super(HttpStatus.BAD_REQUEST, message + " is unknown");
    }
}
