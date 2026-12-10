package jgobeaux.cookingapp_back_end.services.recipes.impl;

import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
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

    @Override
    public Recipe save(Recipe recipe) {

        return recipeRepository.save(recipe);

    }

    @Override
    public void delete(Long recipeId) {

        if(!recipeRepository.existsById(recipeId))
        {
            throw new RuntimeException();
        }

        recipeRepository.deleteById(recipeId);

    }

    @Override
    public void update(Long RecipeId, Recipe recipe) {

        Recipe existing = recipeRepository.findById(RecipeId).orElseThrow();

        existing.setTitle(recipe.getTitle());
        existing.setDescription(recipe.getDescription());
        existing.setIngredients(recipe.getIngredients());
        existing.setSteps(recipe.getSteps());
        existing.setTags(recipe.getTags());
        existing.setUpdatedAt(Instant.now());
        existing.setCookingTime(recipe.getCookingTime());
        existing.setPreparationTime(recipe.getPreparationTime());

        recipeRepository.save(existing);
    }


}
