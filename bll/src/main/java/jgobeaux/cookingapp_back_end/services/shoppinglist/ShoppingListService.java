package jgobeaux.cookingapp_back_end.services.shoppinglist;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeIngredient;
import jgobeaux.cookingapp_back_end.entities.shoppinglist.ToBuy;

import java.math.BigDecimal;

public interface ShoppingListService {

    void addToShoppingList(User user, RecipeIngredient recipeIngredient);

    ToBuy addToShoppingList(User user, Ingredient ingredient, BigDecimal quantity);

    void changeQuantityNeeded(Long itemId, BigDecimal quantity, User user);

    void deleteItemToBuy(Long itemId, User user); //là si user fait fausse manip ou n'a plus besoin ingrédient

    void clearShoppingList(User user);

    void confirmPurchaseAndDelete(Long itemId, User user); //là pour confirmer l'achat et ajouter la nouvelle quantity a la pantry

}
