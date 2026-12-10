package jgobeaux.cookingapp_back_end.entities.recipes;

import jakarta.persistence.*;
import jgobeaux.cookingapp_back_end.enums.MesurementUnit;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter @Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Ingredients {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String  name;

    @ManyToMany(fetch = FetchType.EAGER)
    private IngredientCategories categories;

}
