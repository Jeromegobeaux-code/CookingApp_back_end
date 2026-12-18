package jgobeaux.cookingapp_back_end.services.shoppinglist;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeIngredient;
import jgobeaux.cookingapp_back_end.entities.shoppinglist.ToBuy;
import jgobeaux.cookingapp_back_end.models.AddPantryItemCommand;
import jgobeaux.cookingapp_back_end.repositories.shoppinglist.ToBuyRepository;
import jgobeaux.cookingapp_back_end.services.pantry.PantryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ShoppingListServiceImpl implements ShoppingListService{

    private final ToBuyRepository toBuyRepository;
    private final PantryService pantryService;

    @Override
    public void addToShoppingList(User user, RecipeIngredient recipeIngredient) {

        addToShoppingList(user,recipeIngredient.getIngredient(),recipeIngredient.getQuantity());

    }

    @Override
    public ToBuy addToShoppingList(User user, Ingredient ingredient, BigDecimal quantity) {

        ToBuy newItem = new ToBuy();

        return toBuyRepository.save(newItem);
    }

    @Override
    public void changeQuantityNeeded(Long itemId, BigDecimal quantity, User user) {

        ToBuy item = toBuyRepository.findById(itemId).orElseThrow();

        if(!user.equals(item.getUser()))
        {
            throw new RuntimeException("Item not found");
        }
        else
        {
            item.setQuantityNeeded(quantity);
        }

        toBuyRepository.save(item);

    }

    @Override
    public void deleteItemToBuy(Long itemId, User user) {

        ToBuy item = toBuyRepository.findById(itemId).orElseThrow();

        if(!user.equals(item.getUser()))
        {
            throw new RuntimeException("Item not found");
        }
        else
        {
           toBuyRepository.delete(item);
        }

    }

    @Override
    public void clearShoppingList(User user) {
        //SUPPRIMER TOUT TOBUY LIE A UTILISATEUR DONNE
    }

    @Override
    public void confirmPurchaseAndDelete(Long itemId, User user) {

        ToBuy item = toBuyRepository.findById(itemId).orElseThrow();

        //TODO prévoir comment encoder date de péremption

        AddPantryItemCommand cmd = new AddPantryItemCommand(item.getIngredient().getId(),item.getQuantityNeeded(), LocalDate.now());

        pantryService.addToStock(cmd,user);

        toBuyRepository.deleteById(itemId);

    }
}
