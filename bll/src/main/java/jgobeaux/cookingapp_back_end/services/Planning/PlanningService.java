package jgobeaux.cookingapp_back_end.services.Planning;


import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.models.PlanMealCommand;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface PlanningService {

    List<PlannedMeal> getMeals(User user, LocalDate from, LocalDate to);
    PlannedMeal plan(PlanMealCommand command, User user);
    PlannedMeal update(Long id, PlanMealCommand command, User user);
    void delete(Long id, User user);

}
