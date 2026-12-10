package jgobeaux.cookingapp_back_end.services.recipes;

import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.specifications.SearchSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Map;

public interface RecipeService {

    public Page<Recipe> findRecipes(Map<String, String> params, Pageable pageable);


    public Recipe findById(Long id);


    public Recipe save(Recipe recipe);


    public void delete(Long recipeId);


    public void update(Long RecipeId, Recipe recipe);

}
