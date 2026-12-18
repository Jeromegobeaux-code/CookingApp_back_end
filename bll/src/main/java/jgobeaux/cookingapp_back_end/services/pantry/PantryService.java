package jgobeaux.cookingapp_back_end.services.pantry;


import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import jgobeaux.cookingapp_back_end.models.AddPantryItemCommand;
import jgobeaux.cookingapp_back_end.models.UpdatePantryItemCommand;

import java.math.BigDecimal;
import java.util.List;

public interface PantryService {

    void addAllToStock(List<AddPantryItemCommand> items, User owner);

    void addToStock(AddPantryItemCommand cmd, User owner);
    //réellement utile ? addAll avec un seul item dans liste pouurait faire la memee chose ?

    void updateItemFromStock(UpdatePantryItemCommand cmd, User owner);

    void clearStock(User Owner);

    void remove (Long Id, User user);

    List<PantryItem> getStock(User owner);

}
