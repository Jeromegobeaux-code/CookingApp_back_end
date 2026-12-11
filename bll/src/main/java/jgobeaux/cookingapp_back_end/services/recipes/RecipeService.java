package jgobeaux.cookingapp_back_end.services.recipes;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.models.RecipeCommand;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface RecipeService {

     Page<Recipe> findRecipes(Map<String, String> params, Pageable pageable);

    Recipe findById(Long id);

    Recipe create(RecipeCommand command, User author);

    Recipe update(Long id, RecipeCommand command, User requester);

    void delete(Long id, User requester);

}
