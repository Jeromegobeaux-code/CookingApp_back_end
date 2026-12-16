package jgobeaux.cookingapp_back_end.services.pantry.impl;

import jakarta.transaction.Transactional;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.exceptions.RecipeExceptions.UnknownReferenceException;
import jgobeaux.cookingapp_back_end.exceptions.pantryExceptions.PantryItemNotFoundException;
import jgobeaux.cookingapp_back_end.models.AddPantryItemCommand;
import jgobeaux.cookingapp_back_end.repositories.ingredients.IngredientsRepository;
import jgobeaux.cookingapp_back_end.repositories.pantry.PantryItemRepository;
import jgobeaux.cookingapp_back_end.services.pantry.PantryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@Service
public class PantryServiceImpl implements PantryService {

    private final PantryItemRepository pantryRepository;
    private final IngredientsRepository ingredientsRepository;

    @Override
    @Transactional
    public void addAllToStock(List<AddPantryItemCommand> items, User owner) {

        for(AddPantryItemCommand cmd  : items)
        {
            addToStock(cmd, owner);
        }

    }

    @Override
    @Transactional
    public void addToStock(AddPantryItemCommand cmd, User owner) {

        Ingredient ingredient = ingredientsRepository.findById(cmd.ingredientId())
                .orElseThrow(() -> new UnknownReferenceException("ingredient"));

       //regarde si user a déjà cet aliment dans sa pantry. Si oui, comparer date expiration, si les meme augmenter quantité existante, sinon créé nouvel item

        if(!pantryRepository.existsByUserIdAndIngredientId(owner.getId(),ingredient.getId()))
        {
            PantryItem pantryItem = new PantryItem();
            pantryRepository.save(pantryItem);
        }
        else
        {
            PantryItem existing = pantryRepository.findByUserIdAndIngredientId(owner.getId(),ingredient.getId()).orElseThrow();

            if(existing.getExpiration().isEqual(cmd.expirationDate()))
            {
               existing.setQuantity(existing.getQuantity().add(cmd.quantity()));
            }
            else{
                PantryItem pantryItem = new  PantryItem(ingredientsRepository.findById(cmd.ingredientId()).orElseThrow(),owner,cmd.quantity(),cmd.expirationDate());

                pantryRepository.save(pantryItem);
            }
        }



    }

    @Override
    @Transactional
    public void deleteItemFromStock(Long pantryItemId, User owner) {

        PantryItem pantryItem = pantryRepository.findById(pantryItemId).orElseThrow();

        if (!pantryItem.getOwner().equals(owner)) {
            throw new RuntimeException("Le pantryItem n'existe pas");
        }

        pantryRepository.deleteById(pantryItemId);

    }

    @Override
    @Transactional
    public void updateItemFromStock(BigDecimal quantity, Long itemId, User owner) {
        PantryItem pantryItem = findOwned(itemId, owner);

        pantryItem.setQuantity(quantity);

        pantryRepository.save(pantryItem);
    }

    @Override
    @Transactional
    public void clearStock(User Owner) {

        pantryRepository.deleteAllByUserId(Owner.getId());

    }

    @Override
    @Transactional
    public void remove(Long Id, User user) {
        pantryRepository.delete(findOwned(Id, user));
    }

    @Override
    @Transactional
    public List<PantryItem> getStock(User owner) {

        List<PantryItem> items = pantryRepository.findByUserId(owner.getId());

        return items;
    }

    private PantryItem findOwned(Long id, User user) {
        return pantryRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(PantryItemNotFoundException::new);

    }
}