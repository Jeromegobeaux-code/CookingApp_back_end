package jgobeaux.cookingapp_back_end.exceptions.PlanningEceptions;

import jgobeaux.cookingapp_back_end.exceptions.BaseException;
import org.springframework.http.HttpStatus;

public class PlanningException extends BaseException {
    public PlanningException(HttpStatus status, Object body) {
        super(status, body, "Planning");
    }
}
