package jgobeaux.cookingapp_back_end.services.recipes;

import java.util.List;

public interface recipeService {

    List<Recipe> GetMyRecipes();

    Recipe GetRecipeDetails();

    Recipe CreateNewRecipe();

}
