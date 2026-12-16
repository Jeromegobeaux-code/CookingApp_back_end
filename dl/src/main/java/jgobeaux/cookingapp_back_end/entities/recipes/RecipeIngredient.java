package jgobeaux.cookingapp_back_end.entities.recipes;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jgobeaux.cookingapp_back_end.enums.MeasurementUnit;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Setter @Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Table(name = "Recipe_Ingredients")
@NoArgsConstructor
public class RecipeIngredient {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch =FetchType.LAZY, optional =false)
    private Recipe recipe;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Ingredient ingredient;

    @Column(nullable = false, precision = 10, scale = 2) @Min(0)
    private BigDecimal quantity;


}