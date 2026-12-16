package jgobeaux.cookingapp_back_end.services.shoppinglist;

import jgobeaux.cookingapp_back_end.entities.shoppinglist.ItemsToBuy;

import java.math.BigDecimal;

public interface ShoppingListService {

    ItemsToBuy addToShoppingList();

    Void changeQuantityNeeded(Long itemId, BigDecimal quantity);

    Void deleteItemToBuy(Long itemId); //là si user fait fausse manip ou n'a plus besoin ingrédient

    Void confirmPurchaseAndDelete(Long itemId); //là pour confirmer l'achat et ajouter la nouvelle quantity a la pantry

}
