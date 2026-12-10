package jgobeaux.cookingapp_back_end.entities.recipes;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
public class IngredientCategories {

    @Id
    Long id;
    
    @Setter
    String name;

}
