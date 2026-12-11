package jgobeaux.cookingapp_back_end.Models.Responses.Recipes;

import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;

import java.time.Instant;
import java.util.List;

public record RecipeDetailsResponse(
        Long id, String title, String description,
        int preparationTime, int cookingTime, int totalTime,int servings,
        List<TagsResponse> tags, AuthorResponse author,
        List<IngredientLineResponse> ingredients,
        List<StepResponse> steps,
        Instant createdAt, Instant updatedAt
)
{


}
