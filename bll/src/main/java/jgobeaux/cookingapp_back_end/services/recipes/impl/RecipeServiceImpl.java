package jgobeaux.cookingapp_back_end.services.recipes.impl;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.entities.recipes.*;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import jgobeaux.cookingapp_back_end.exceptions.RecipeExceptions.RecipeNotFoundException;
import jgobeaux.cookingapp_back_end.exceptions.RecipeExceptions.UnknownReferenceException;
import jgobeaux.cookingapp_back_end.models.RecipeCommand;
import jgobeaux.cookingapp_back_end.repositories.ingredients.IngredientsRepository;
import jgobeaux.cookingapp_back_end.repositories.planning.PlannedMealRepository;
import jgobeaux.cookingapp_back_end.repositories.recipes.RecipeRepository;
import jgobeaux.cookingapp_back_end.repositories.recipes.RecipeTagsRepository;
import jgobeaux.cookingapp_back_end.services.recipes.RecipeService;
import jgobeaux.cookingapp_back_end.specifications.SearchSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService {

    private final RecipeRepository recipeRepository;
    private final RecipeTagsRepository tagsRepository;
    private final IngredientsRepository ingredientsRepository;
    private final PlannedMealRepository plannedMealRepository;

    @Override
    @Transactional(readOnly = true)
    public Page<Recipe> findRecipes(Map<String, String> params, Pageable pageable) {
        Specification<Recipe> spec = Specification.allOf(SearchSpecification.search(params));
        return recipeRepository.findAll(spec, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Recipe findById(Long id) {
        return recipeRepository.findById(id).orElseThrow(() -> new RecipeNotFoundException());
    }

    @Override
    @Transactional
    public Recipe create(RecipeCommand command, User author) {
        Recipe recipe = new Recipe();
        recipe.setAuthor(author);
        recipe.setCreatedAt(Instant.now());
        apply(recipe, command);
        return recipeRepository.save(recipe);
    }

    @Override
    @Transactional
    public Recipe update(Long id, RecipeCommand command, User requester) {
        Recipe recipe = recipeRepository.findById(id).orElseThrow(() -> new RecipeNotFoundException());
        checkCanModify(recipe, requester);
        apply(recipe, command);
        return recipe; // pas de save() : l'entité est gérée, Hibernate enregistre les changements au commit
    }

    @Override
    @Transactional
    public void delete(Long id, User requester) {
        Recipe recipe = recipeRepository.findById(id).orElseThrow(() -> new RecipeNotFoundException());

        if(plannedMealRepository.existsByRecipeId(recipe.getId()))
        {
            //TODO change code to auto delete planned meal with recipe for release
            throw new RuntimeException("Planned meal exists wit recipe : can't delete it");
        }

        checkCanModify(recipe, requester);
        recipeRepository.delete(recipe);
    }

    // ------------------------------------------------------------------
    // Command -> entités : c'est ici que les ids sont résolus en entités
    // ------------------------------------------------------------------

    private void apply(Recipe recipe, RecipeCommand cmd) {
        recipe.setTitle(cmd.title());
        recipe.setDescription(cmd.description());
        recipe.setPreparationTime(cmd.preparationTime());
        recipe.setCookingTime(cmd.cookingTime());
        recipe.setServings(cmd.servings());
        recipe.setUpdatedAt(Instant.now());

        recipe.getTags().clear();
        recipe.getTags().addAll(loadTags(cmd.tagIds()));

        Map<Long, Ingredient> ingredientsById = loadIngredients(cmd.ingredients());
        recipe.getIngredients().clear();
        for (RecipeCommand.IngredientLine line : cmd.ingredients()) {
            RecipeIngredient recipeIngredient = new RecipeIngredient();
            recipeIngredient.setIngredient(ingredientsById.get(line.ingredientId()));
            recipeIngredient.setQuantity(line.quantity());
            recipe.addIngredient(recipeIngredient);
        }


        recipe.getSteps().clear();
        for (int i = 0; i < cmd.steps().size(); i++) {
            recipe.addStep(new RecipeStep(i + 1, cmd.steps().get(i), recipe));
        }
    }

    private Set<RecipeTag> loadTags(Set<Long> ids) {
        if (ids.isEmpty()) {
            return Set.of();
        }
        List<RecipeTag> found = tagsRepository.findAllById(ids);
        if (found.size() != ids.size()) {
            Set<Long> foundIds = found.stream().map(RecipeTag::getId).collect(Collectors.toSet());
            Long missing = ids.stream().filter(id -> !foundIds.contains(id)).findFirst().orElseThrow();
            throw new UnknownReferenceException("tag");
        }
        return new HashSet<>(found);
    }

    private Map<Long, Ingredient> loadIngredients(List<RecipeCommand.IngredientLine> lines) {
        List<Long> ids = lines.stream().map(RecipeCommand.IngredientLine::ingredientId).distinct().toList();
        Map<Long, Ingredient> byId = ingredientsRepository.findAllById(ids).stream()
                .collect(Collectors.toMap(Ingredient::getId, Function.identity()));
        for (Long id : ids) {
            if (!byId.containsKey(id)) {
                throw new UnknownReferenceException("ingredient");
            }
        }
        return byId;
    }

    private void checkCanModify(Recipe recipe, User requester) {
        boolean isOwner = recipe.getAuthor().getId().equals(requester.getId());
        boolean isAdmin = requester.getUserRole() == UserRole.admin;
        if (!isOwner && !isAdmin) {
            throw new AccessDeniedException("You can only modify your own recipes");
        }
    }


}
