package jgobeaux.cookingapp_back_end.exceptions.RecipeException;

import jgobeaux.cookingapp_back_end.exceptions.BaseException;
import org.springframework.http.HttpStatus;

public class RecipeException extends BaseException {
        public RecipeException(HttpStatus httpStatus, Object body) {
        super(httpStatus,body,"Recipe");
    }
 }

