package jgobeaux.cookingapp_back_end.entities.pantry;

import jakarta.persistence.*;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredients;
import jgobeaux.cookingapp_back_end.enums.MesurementUnit;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Entity
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class PantryItem {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    Long id;

    Ingredients ingredient;

    int quantity;

    @Enumerated(EnumType.STRING)
    MesurementUnit mesurementUnit;


}
