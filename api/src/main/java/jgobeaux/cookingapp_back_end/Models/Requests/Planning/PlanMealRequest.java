package jgobeaux.cookingapp_back_end.Models.Requests.Planning;

import jakarta.validation.constraints.NotNull;
import jgobeaux.cookingapp_back_end.enums.MealType;

import java.time.LocalDate;

public record PlanMealRequest(
        @NotNull LocalDate date,
        @NotNull MealType mealType,
        @NotNull Long recipeId) {
}
