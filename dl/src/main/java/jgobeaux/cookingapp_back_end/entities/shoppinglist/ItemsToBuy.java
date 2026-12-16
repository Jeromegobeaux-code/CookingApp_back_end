package jgobeaux.cookingapp_back_end.entities.shoppinglist;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity @NoArgsConstructor
@Getter @EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ItemsToBuy {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @NotNull
    private User user;

    @ManyToOne @NotNull
    private Ingredient ingredient;

    @Positive
    private BigDecimal quantityNeeded;

    public  ItemsToBuy(User user, Ingredient ingredient, BigDecimal quantity)
    {
        this.user = user;
        this.ingredient = ingredient;
        this.quantityNeeded = quantity;
    }
}
