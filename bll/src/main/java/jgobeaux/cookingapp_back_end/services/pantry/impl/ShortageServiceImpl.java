package jgobeaux.cookingapp_back_end.services.pantry.impl;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeIngredient;
import jgobeaux.cookingapp_back_end.repositories.pantry.PantryItemRepository;
import jgobeaux.cookingapp_back_end.repositories.planning.PlannedMealRepository;
import jgobeaux.cookingapp_back_end.services.pantry.ShortageService;
import jgobeaux.cookingapp_back_end.services.shoppinglist.ShoppingListService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.Bidi;
import java.util.List;

import static javax.swing.Spring.scale;

@Service
@RequiredArgsConstructor
public class ShortageServiceImpl implements ShortageService {

    private final PantryItemRepository pantryItemRepository;
    private final ShoppingListService  shoppingListService;
    private final PlannedMealRepository plannedMealRepository;


    @Override
    public void checkShortage(PlannedMeal meal, User user) {

        for (RecipeIngredient recipeIngredient : meal.getRecipe().getIngredients())
        {
            //REGARDER SI INGREDIENT EST PRESENT DANS PANTRY USER, SINON AJOUTER LISTE DE COURSE

            if(!pantryItemRepository.existsByUserIdAndIngredientId(user.getId(), recipeIngredient.getId()))
            {
                shoppingListService.addToShoppingList(user, recipeIngredient);
            }

            //REGARDER SI INGREDIENT DANS PANTRY USER NE SERA PAS PERIME D'ICI REPAS? SINON AJOUTER LISTE DE COURSE

            PantryItem stock = pantryItemRepository.findByUserIdAndIngredientId(user.getId(),recipeIngredient.getIngredient().getId()).orElse(null);


            assert stock != null;
            if(stock.getExpiration().isBefore(meal.getDate()))
            {
                shoppingListService.addToShoppingList(user, recipeIngredient);
            }

            //REGARDER SI AUTRES RECETTES PLANED MEAL PRÉVOIENT D'UTILISER INGREDIENTS, SI OUI VERIFIER SI STOCK SUFFISANT, SINON EN RACHETER QUANTITE MANQUANTE

            BigDecimal totalQuantity = recipeIngredient.getQuantity();

            for (PlannedMeal otherMeal : plannedMealRepository.findByUserAndIngredient(user.getId(),recipeIngredient.getIngredient().getId()))
            {
                totalQuantity.add(getQuantityOfSharedIngredient(otherMeal,recipeIngredient.getIngredient()));
            };

            if(totalQuantity.compareTo(stock.getQuantity()) > 0)
            {
                //ON AJOUTER A LA LISTE DE COURSE L'INGREDIENT ET LA QUANTITE QU'IL MANQUE

                BigDecimal quantityToBuy = totalQuantity.subtract(stock.getQuantity());

                shoppingListService.addToShoppingList(user, recipeIngredient.getIngredient(),quantityToBuy);
            }

        }

    }

       public BigDecimal getQuantityOfSharedIngredient(PlannedMeal meal, Ingredient ingredient)
    {
        Recipe recipe = meal.getRecipe();

        return recipe.getIngredients().stream()
        .filter(ri -> ri.getIngredient().getId().equals(ingredient.getId()))
        .findFirst().get().getQuantity();
    }

}
