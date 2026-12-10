package jgobeaux.cookingapp_back_end.Models.Requests.Recipes;

import jgobeaux.cookingapp_back_end.entities.recipes.Ingredients;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeStep;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeTags;

import java.util.List;

public record NewRecipeRequest(String title, List<RecipeTags> tags, List<Ingredients> ingredients, List<RecipeStep> steps){

    public Recipe toRecipe()
    {
        return new Recipe();
    }
}
