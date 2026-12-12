package jgobeaux.cookingapp_back_end.Models.Responses.Planning;

import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.RecipeSummaryResponse;
import jgobeaux.cookingapp_back_end.enums.MealType;

import java.time.LocalDate;

public record PlanMealResponse(
        Long id, LocalDate date,
        MealType mealType,
        RecipeSummaryResponse recipe)
{

}
