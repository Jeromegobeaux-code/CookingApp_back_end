package jgobeaux.cookingapp_back_end.entities.pantry;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class PantryItem {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ingredient_id", nullable = false, updatable = false)
    private Ingredient ingredient;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User owner;

    @Setter
    @Min(0) @Column(nullable = false, precision = 12, scale = 3)
    private BigDecimal quantity;

    @Setter
    @Column(name = "expiration_date", nullable = true)
    private LocalDate expiration;


    public PantryItem(Ingredient ingredient, User owner , BigDecimal quantity)
    {
        this.owner = owner;
        this.ingredient = ingredient;
        this.quantity = quantity;
        this.expiration=null;
    }

    public PantryItem(Ingredient ingredient, User owner , BigDecimal quantity, LocalDate expiration)
    {
        this.owner = owner;
        this.ingredient = ingredient;
        this.quantity = quantity;
        this.expiration = expiration;
    }

    public void addQuantity(BigDecimal toAdd)
    {
        this.quantity = this.quantity.add(toAdd);
    }

    public void removeQuantity(BigDecimal toRemove)
    {
          this.quantity = this.quantity.subtract(toRemove);
    }

}
