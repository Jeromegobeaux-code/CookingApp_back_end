package jgobeaux.cookingapp_back_end.services.pantry.impl;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeIngredient;
import jgobeaux.cookingapp_back_end.entities.shoppinglist.ToBuy;
import jgobeaux.cookingapp_back_end.repositories.pantry.PantryItemRepository;
import jgobeaux.cookingapp_back_end.repositories.planning.PlannedMealRepository;
import jgobeaux.cookingapp_back_end.repositories.shoppinglist.ToBuyRepository;
import jgobeaux.cookingapp_back_end.services.pantry.ShortageService;
import jgobeaux.cookingapp_back_end.services.shoppinglist.ShoppingListService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShortageServiceImpl implements ShortageService {

    private final PantryItemRepository pantryItemRepository;
    private final ShoppingListService shoppingListService;
    private final PlannedMealRepository plannedMealRepository;
    private final ToBuyRepository toBuyRepository;

    @Override
    @Transactional
    public void checkShortage(PlannedMeal meal, User user) {

        LocalDate today = LocalDate.now();

        if (meal.getDate().isBefore(today)) {
            return;
        }

        List<Ingredient> ingredients = meal.getRecipe().getIngredients().stream()
                .map(RecipeIngredient::getIngredient)
                .distinct()
                .toList();

        for (Ingredient ingredient : ingredients) {

            BigDecimal totalNeeded = findTotalNeeded(user,meal,ingredient,today);

            BigDecimal missing = totalNeeded.subtract(GetStockForMealDate(user,ingredient,meal));

            if (missing.signum() <= 0) {
                continue;
            }

            addMissingToList(missing,user,ingredient);
        }
    }

   private BigDecimal findTotalNeeded(User user, PlannedMeal meal, Ingredient ingredient, LocalDate today)
   {
       BigDecimal totalNeeded = quantityIn(meal, ingredient);
            for (PlannedMeal other : plannedMealRepository.findByUserAndIngredient(user.getId(), ingredient.getId())) {
                boolean isSameMeal = meal.getId() != null && meal.getId().equals(other.getId());
                if (!isSameMeal && !other.getDate().isBefore(today)) {
                    totalNeeded = totalNeeded.add(quantityIn(other, ingredient));
                }
            }
       return totalNeeded;
   }

   private BigDecimal quantityIn(PlannedMeal meal, Ingredient ingredient) {
        return meal.getRecipe().getIngredients().stream()
                .filter(ri -> ri.getIngredient().getId().equals(ingredient.getId()))
                .map(RecipeIngredient::getQuantity)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

   private BigDecimal GetStockForMealDate(User user, Ingredient ingredient, PlannedMeal meal)
   {

       return pantryItemRepository
                    .findAllByUserIdAndIngredientId(user.getId(), ingredient.getId())
                    .stream()
                    .filter(item -> item.getExpiration() == null || !item.getExpiration().isBefore(meal.getDate()))
                    .map(PantryItem::getQuantity)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
   }

   private void addMissingToList(BigDecimal missing, User user, Ingredient ingredient)
   {
       BigDecimal alreadyListed = toBuyRepository.findByUserAndIngredient(user, ingredient)
                    .map(ToBuy::getQuantityNeeded)
                    .orElse(BigDecimal.ZERO);

            BigDecimal toAdd = missing.subtract(alreadyListed);

            if (toAdd.signum() > 0) {
                shoppingListService.addToShoppingList(user, ingredient, toAdd);
            }
   }


}