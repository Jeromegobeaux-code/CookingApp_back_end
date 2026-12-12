package jgobeaux.cookingapp_back_end.models;

import jgobeaux.cookingapp_back_end.enums.MealType;

import java.time.LocalDate;

public record PlanMealCommand(LocalDate date, MealType mealType, Long recipeId) {
}
