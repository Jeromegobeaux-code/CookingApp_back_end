package jgobeaux.cookingapp_back_end.exceptions.pantryExceptions;

import jgobeaux.cookingapp_back_end.exceptions.BaseException;
import org.springframework.http.HttpStatus;

public class PantryException extends BaseException {
    public PantryException(HttpStatus httpStatus, Object body) {
        super(httpStatus, body,"Pantry");
    }
}
