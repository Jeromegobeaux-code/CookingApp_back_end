package jgobeaux.cookingapp_back_end.services.pantry;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeIngredient;

public interface ShortageService {

    void checkShortage(PlannedMeal meal, User user);


}
