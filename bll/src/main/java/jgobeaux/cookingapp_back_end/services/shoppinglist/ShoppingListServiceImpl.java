package jgobeaux.cookingapp_back_end.services.shoppinglist;

import jakarta.transaction.Transactional;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeIngredient;
import jgobeaux.cookingapp_back_end.entities.shoppinglist.ToBuy;
import jgobeaux.cookingapp_back_end.models.AddPantryItemCommand;
import jgobeaux.cookingapp_back_end.repositories.shoppinglist.ToBuyRepository;
import jgobeaux.cookingapp_back_end.services.pantry.PantryService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ShoppingListServiceImpl implements ShoppingListService{

    private final ToBuyRepository toBuyRepository;
    private final PantryService pantryService;

    @Override
    @Transactional
    public void addToShoppingList(User user, RecipeIngredient recipeIngredient) {
        addToShoppingList(user, recipeIngredient.getIngredient(), recipeIngredient.getQuantity());
    }

    @Override
    @Transactional
    public ToBuy addToShoppingList(User user, Ingredient ingredient, BigDecimal quantity) {
        if (quantity == null || quantity.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        return toBuyRepository.findByUserAndIngredient(user, ingredient)
                .map(existing -> {
                    existing.setQuantityNeeded(existing.getQuantityNeeded().add(quantity));
                    return toBuyRepository.save(existing);
                })
                .orElseGet(() -> toBuyRepository.save(new ToBuy(user, ingredient, quantity)));
    }

    @Override
    @Transactional
    public void changeQuantityNeeded(Long itemId, BigDecimal quantity, User user) {
        if (quantity == null || quantity.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        ToBuy item = findOwned(itemId, user);
        item.setQuantityNeeded(quantity);
        toBuyRepository.save(item);
    }

    @Override
    @Transactional
    public void deleteItemToBuy(Long itemId, User user) {
        ToBuy item = findOwned(itemId, user);
        toBuyRepository.delete(item);
    }

    @Override
    @Transactional
    public void clearShoppingList(User user) {
        toBuyRepository.deleteAllByUserId(user.getId());
    }

    @Override
    @Transactional
    public void confirmPurchaseAndDelete(Long itemId, User user) {
        ToBuy item = findOwned(itemId, user);

        // TODO : remplacer LocalDate.now() par une date de péremption saisie côté front si disponible
        AddPantryItemCommand cmd = new AddPantryItemCommand(
                item.getIngredient().getId(),
                item.getQuantityNeeded(),
                LocalDate.now()
        );

        pantryService.addToStock(cmd, user);
        toBuyRepository.delete(item);
    }

    private ToBuy findOwned(Long itemId, User user) {
        ToBuy item = toBuyRepository.findById(itemId)
                .orElseThrow(() -> new NoSuchElementException("Shopping list item not found: " + itemId));
        if (!item.getUser().getId().equals(user.getId())) {
            throw new AccessDeniedException("Not allowed to access this shopping list item");
        }
        return item;
    }
}
