package jgobeaux.cookingapp_back_end.services.Planning;

import jakarta.transaction.Transactional;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeIngredient;
import jgobeaux.cookingapp_back_end.exceptions.PlanningEceptions.PlannedMealNotFoundException;
import jgobeaux.cookingapp_back_end.exceptions.PlanningEceptions.SlotAlreadyTakenException;
import jgobeaux.cookingapp_back_end.exceptions.RecipeExceptions.RecipeNotFoundException;
import jgobeaux.cookingapp_back_end.models.PlanMealCommand;
import jgobeaux.cookingapp_back_end.repositories.planning.PlannedMealRepository;
import jgobeaux.cookingapp_back_end.repositories.recipes.RecipeRepository;
import jgobeaux.cookingapp_back_end.services.pantry.ShortageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanningServiceImpl implements  PlanningService
{
    private final PlannedMealRepository plannedMealRepository;
    private final RecipeRepository recipeRepository;
    private final ShortageService shortageService;

    @Override
    public List<PlannedMeal> getMeals(User user, LocalDate from, LocalDate to) {
        return plannedMealRepository.findByUserIdAndDateBetween(user.getId(), from, to).stream()
                .sorted(Comparator.comparing(PlannedMeal::getDate).thenComparing(PlannedMeal::getMealType))
                .toList();
    }

    @Transactional
    @Override
    public PlannedMeal plan(PlanMealCommand command, User user) {
        if (plannedMealRepository.existsByUserIdAndDateAndMealType(user.getId(), command.date(), command.mealType())) {
            throw new SlotAlreadyTakenException();
        }

        Recipe recipe = recipeRepository.findById(command.recipeId())
                .orElseThrow(RecipeNotFoundException::new);

        PlannedMeal meal = plannedMealRepository.save(new PlannedMeal(user, recipe, command.date(), command.mealType()));

        shortageService.checkShortage(meal, user);

        return meal;
    }

    @Transactional
    @Override
    public PlannedMeal update(Long id, PlanMealCommand command, User user) {
        PlannedMeal meal = findOwned(id, user);

        boolean slotChanged = !meal.getDate().equals(command.date()) || meal.getMealType() != command.mealType();
        if (slotChanged && plannedMealRepository.existsByUserIdAndDateAndMealType(user.getId(), command.date(), command.mealType())) {
            throw new SlotAlreadyTakenException();
        }

        Recipe recipe = recipeRepository.findById(command.recipeId())
                .orElseThrow(RecipeNotFoundException::new);

        meal.setDate(command.date());
        meal.setMealType(command.mealType());
        meal.setRecipe(recipe);

        PlannedMeal saved = plannedMealRepository.save(meal);
        shortageService.checkShortage(saved, user);

        return saved;
    }

    @Override
    @Transactional
    public void delete(Long id, User user) {
        plannedMealRepository.delete(findOwned(id, user));
    }

    private PlannedMeal findOwned(Long id, User user) {
        return plannedMealRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(PlannedMealNotFoundException::new);
    }
}
