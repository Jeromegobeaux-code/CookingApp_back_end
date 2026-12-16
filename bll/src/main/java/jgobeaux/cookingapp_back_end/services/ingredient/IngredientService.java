package jgobeaux.cookingapp_back_end.services.ingredient;


import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;

public interface IngredientService {

    Page<Ingredient> getIngredients(Map<String, String> params, Pageable pageable);

    //TODO pour le futur permettre a un admin de créer des ingrédients

}
