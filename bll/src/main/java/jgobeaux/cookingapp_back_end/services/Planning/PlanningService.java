package jgobeaux.cookingapp_back_end.services.Planning;


import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;

import java.time.LocalDate;
import java.util.List;

public interface PlanningService {

    public List<PlannedMeal> getPlannedMeals();

    public List<PlannedMeal> getPlannedMealsByDate(LocalDate date);

    public PlannedMeal getPlannedMealById(Long id);

    public PlannedMeal planNewMeal(LocalDate date, Recipe recipe);

}
