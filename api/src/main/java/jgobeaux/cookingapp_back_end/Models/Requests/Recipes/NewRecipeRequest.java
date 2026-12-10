package jgobeaux.cookingapp_back_end.Models.Requests.Recipes;

import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;

public record NewRecipeRequest() {

    public Recipe toRecipe()
    {
        return new Recipe();
    }
}
