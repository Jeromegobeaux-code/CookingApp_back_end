package jgobeaux.cookingapp_back_end.exceptions.PlanningEceptions;

import org.springframework.http.HttpStatus;

public class PlannedMealNotFoundException extends PlanningException {
    public PlannedMealNotFoundException() {
        super(HttpStatus.NOT_FOUND,"Unknown planned meal");
    }
}
