package jgobeaux.cookingapp_back_end.exceptions.pantryExceptions;

import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;

public class PantryItemNotFoundException extends PantryException {
    public PantryItemNotFoundException() {
        super(HttpStatus.NOT_FOUND, "Item not found in user pantry");
    }
}
