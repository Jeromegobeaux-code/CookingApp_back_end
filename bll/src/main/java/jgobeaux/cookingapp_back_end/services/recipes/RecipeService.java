package jgobeaux.cookingapp_back_end.services.recipes;


import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeTags;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;
import java.util.Optional;

public interface RecipeService {

    Page<Recipe> findRecipes(Map<String, String> params, Pageable pageable);
    Recipe findById(Long id);
    Recipe save(Recipe recipe);
    void delete(Long recipeId);
    void update(Long RecipeId, Recipe recipe);


}
