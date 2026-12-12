package jgobeaux.cookingapp_back_end.exceptions.RecipeExceptions;

import org.springframework.http.HttpStatus;

public class RecipeNotFoundException extends RecipeException {
    public RecipeNotFoundException(String message) {
        super(HttpStatus.NOT_FOUND,message);
    }

    public RecipeNotFoundException() {
        super(HttpStatus.NOT_FOUND,"Unknow Recipe");
    }
}
