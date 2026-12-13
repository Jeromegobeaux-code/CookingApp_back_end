package jgobeaux.cookingapp_back_end.services.pantry;


import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;

import java.util.List;

public interface PantryService {

    void addItemsToStock(List<PantryItem> items);

    void deleteItemsFromStock();

    void updateItemsFromStock(int newQuantity, Long itemId);

    void clearStock(User Owner);

    List<PantryItem> getStockFromPantry(User owner);

}
