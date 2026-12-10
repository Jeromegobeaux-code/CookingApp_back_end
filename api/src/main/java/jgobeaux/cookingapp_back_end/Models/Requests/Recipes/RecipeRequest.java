package jgobeaux.cookingapp_back_end.Models.Requests.Recipes;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredients;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeStep;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeTags;

import java.util.List;
import java.util.Set;

public record RecipeRequest(
        @NotBlank @Size(max = 150) String title,
        @Size(max = 2000) String description,
        @PositiveOrZero int preparationTime,
        @PositiveOrZero int cookingTime,
        @Min(1) int servings,
        Set<Long> tagIds,
        @NotEmpty @Valid List<IngredientLineRequest> ingredients,
        @NotEmpty @Valid List<StepRequest> steps
)
{
    public Recipe toRecipe()
    {
        return new Recipe();
    }
}
