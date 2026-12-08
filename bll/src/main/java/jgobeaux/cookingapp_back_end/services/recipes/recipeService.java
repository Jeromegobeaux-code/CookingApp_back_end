package jgobeaux.cookingapp_back_end.services.recipes;

import jgobeaux.cookingapp_back_end.entities.Recipe;

import java.util.List;

public interface recipeService {

    List<Recipe> GetMyRecipes();

    Recipe GetRecipeDetails();

    Recipe CreateNewRecipe();

}
