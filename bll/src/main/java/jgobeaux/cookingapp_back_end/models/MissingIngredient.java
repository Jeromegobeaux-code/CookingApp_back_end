package jgobeaux.cookingapp_back_end.models;

import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;

import java.math.BigDecimal;

public record MissingIngredient(Ingredient ingredient, BigDecimal quantity)  {
}
