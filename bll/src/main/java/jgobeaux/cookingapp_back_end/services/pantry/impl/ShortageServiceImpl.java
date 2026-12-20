package jgobeaux.cookingapp_back_end.services.pantry.impl;

import jakarta.transaction.Transactional;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeIngredient;
import jgobeaux.cookingapp_back_end.models.MissingIngredient;
import jgobeaux.cookingapp_back_end.repositories.pantry.PantryItemRepository;
import jgobeaux.cookingapp_back_end.repositories.planning.PlannedMealRepository;
import jgobeaux.cookingapp_back_end.services.pantry.ShortageService;
import jgobeaux.cookingapp_back_end.services.shoppinglist.ShoppingListService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.Bidi;
import java.time.LocalDate;
import java.util.List;

import static javax.swing.Spring.scale;

@Service
@RequiredArgsConstructor
public class ShortageServiceImpl implements ShortageService {

    private final PantryItemRepository pantryItemRepository;
    private final ShoppingListService shoppingListService;
    private final PlannedMealRepository plannedMealRepository;

    @Override
    @Transactional
    public void checkShortage(PlannedMeal meal, User user) {
        LocalDate mealDate = meal.getDate();

        for (RecipeIngredient recipeIngredient : meal.getRecipe().getIngredients()) {
            Ingredient ingredient = recipeIngredient.getIngredient();

            // 1. Besoin total : repas courant + autres repas planifiés partageant l'ingrédient
            BigDecimal totalNeeded = recipeIngredient.getQuantity();
            List<PlannedMeal> otherMeals = plannedMealRepository.findByUserAndIngredient(user.getId(), ingredient.getId());
            for (PlannedMeal otherMeal : otherMeals) {
                boolean isSameMeal = meal.getId() != null && meal.getId().equals(otherMeal.getId());
                if (!isSameMeal) {
                    totalNeeded = totalNeeded.add(getQuantityOfSharedIngredient(otherMeal, ingredient));
                }
            }

            // 2. Stock disponible non périmé à la date du repas (expiration null = pas de péremption)
            BigDecimal availableQuantity = pantryItemRepository
                    .findAllByUserIdAndIngredientId(user.getId(), ingredient.getId())
                    .stream()
                    .filter(item -> item.getExpiration() == null || !item.getExpiration().isBefore(mealDate))
                    .map(PantryItem::getQuantity)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            // 3. Ajout unique du manque réel à la liste de courses
            if (totalNeeded.compareTo(availableQuantity) > 0) {
                BigDecimal quantityToBuy = totalNeeded.subtract(availableQuantity);
                shoppingListService.addToShoppingList(user, ingredient, quantityToBuy);
            }
        }
    }

    private BigDecimal getQuantityOfSharedIngredient(PlannedMeal meal, Ingredient ingredient) {
        Recipe recipe = meal.getRecipe();
        return recipe.getIngredients().stream()
                .filter(ri -> ri.getIngredient().getId().equals(ingredient.getId()))
                .map(RecipeIngredient::getQuantity)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
