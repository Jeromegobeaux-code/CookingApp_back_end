package jgobeaux.cookingapp_back_end.Models.Responses.ingredients;

import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.entities.recipes.IngredientCategory;
import jgobeaux.cookingapp_back_end.enums.MeasurementUnit;

public record GetIngredientResponse(String name, MeasurementUnit unit, IngredientCategory category) {

    public static GetIngredientResponse fromIngredient(Ingredient ingredient) {
        return new GetIngredientResponse
                (
                        ingredient.getName(),
                        ingredient.getUnit(),
                        ingredient.getCategory()
                );
    }

}
