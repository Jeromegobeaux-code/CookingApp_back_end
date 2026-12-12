package jgobeaux.cookingapp_back_end.exceptions.PlanningEceptions;

import org.springframework.http.HttpStatus;

public class SlotAlreadyTakenException extends PlanningException {
    public SlotAlreadyTakenException() {
        super(HttpStatus.CONFLICT,"This meal slot is already taken");
    }
}
