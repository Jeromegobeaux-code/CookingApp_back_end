package jgobeaux.cookingapp_back_end.models;

import jgobeaux.cookingapp_back_end.enums.MeasurementUnit;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public record RecipeCommand(String title,
                            String description,
                            int preparationTime,
                            int cookingTime,
                            int servings,
                            Set<Long> tagIds,
                            List<IngredientLine> ingredients,
                            List<String> steps
)
{

    public RecipeCommand {
        tagIds = tagIds == null ? Set.of() : tagIds;
        ingredients = ingredients == null ? List.of() : ingredients;
        steps = steps == null ? List.of() : steps;
    }

    public record IngredientLine(Long ingredientId, BigDecimal quantity, MeasurementUnit unit) {
    }
}
