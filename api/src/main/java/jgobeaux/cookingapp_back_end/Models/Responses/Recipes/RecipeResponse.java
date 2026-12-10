package jgobeaux.cookingapp_back_end.Models.Responses.Recipes;

import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;

public record RecipeResponse(String title) {

    public static RecipeResponse fromEntity(Recipe recipe)
    {
        return  new RecipeResponse(recipe.getTitle());
    }

}
