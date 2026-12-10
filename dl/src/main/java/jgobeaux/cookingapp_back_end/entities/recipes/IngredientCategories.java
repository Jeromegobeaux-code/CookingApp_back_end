package jgobeaux.cookingapp_back_end.entities.recipes;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class IngredientCategories {

    @Id
    Long id;

    String name;

}
