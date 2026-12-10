package jgobeaux.cookingapp_back_end.entities.recipes;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class RecipeStep {

    @EqualsAndHashCode.Include
    @Id @GeneratedValue
    private Long id;

    @Column(nullable = false)
    private int position;

    @Column(nullable = false)
    private String instruction;

    private Recipe recipe;
}
