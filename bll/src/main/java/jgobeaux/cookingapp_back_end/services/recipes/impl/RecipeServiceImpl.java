package jgobeaux.cookingapp_back_end.services.recipes.impl;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeStep;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeTags;
import jgobeaux.cookingapp_back_end.repositories.RecipeRepository;
import jgobeaux.cookingapp_back_end.repositories.RecipeTagsRepository;
import jgobeaux.cookingapp_back_end.services.recipes.RecipeService;
import jgobeaux.cookingapp_back_end.specifications.SearchSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {

    private  final RecipeRepository recipeRepository;

    @Override
    public Page<Recipe> findRecipes(Map<String, String> params, Pageable pageable) {

        Specification<Recipe> spec = Specification.allOf(SearchSpecification.search(params));

        return  recipeRepository.findAll(spec, pageable);
    }

    @Override
    public Recipe findById(Long id) {

        return recipeRepository.findById(id).orElseThrow();

    }

    @Transactional
    @Override
    public Recipe save(Recipe recipe) {

        return recipeRepository.save(recipe);

    }

    @Transactional
    @Override
    public void delete(User user, Long recipeId) {

        if(!recipeRepository.existsById(recipeId))
        {
            throw new RuntimeException();
        }
        Recipe recipe = recipeRepository.findById(recipeId).get();
        if(!recipe.getAuthor().getId().equals(user.getId()))
        {
            throw  new RuntimeException();
        }

        recipeRepository.deleteById(recipeId);

    }

    @Transactional
    public Recipe update(Long id, RecipeCommand cmd) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RecipeNotFoundException(id));
        recipe.setTitle(cmd.title());
        // ... description, temps, servings
        recipe.getSteps().clear();                                  // orphanRemoval
        for (int i = 0; i < cmd.steps().size(); i++)
            recipe.addStep(new RecipeStep(i + 1, cmd.steps().get(i), recipe));
        // pareil pour les ingrédients : clear() puis addIngredient(...)
        recipe.setUpdatedAt(Instant.now());
        return recipe;   // pas de save() : l'entité est déjà gérée dans la transaction
    }


}
