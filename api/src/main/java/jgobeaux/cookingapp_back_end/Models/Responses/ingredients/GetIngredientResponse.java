package jgobeaux.cookingapp_back_end.Models.Responses.ingredients;

import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.enums.MeasurementUnit;

public record GetIngredientResponse(Long id, String name, MeasurementUnit unit, String category) {
    public static GetIngredientResponse fromIngredient(Ingredient i) {
        return new GetIngredientResponse(i.getId(), i.getName(), i.getUnit(),
                i.getCategory() == null ? null : i.getCategory().getName());
    }
}
