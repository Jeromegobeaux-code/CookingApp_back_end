package jgobeaux.cookingapp_back_end.entities.recipes;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
public class IngredientCategories {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Setter
    String name;

    public IngredientCategories(String _name)
    {
        this.name=_name;
    }
}
