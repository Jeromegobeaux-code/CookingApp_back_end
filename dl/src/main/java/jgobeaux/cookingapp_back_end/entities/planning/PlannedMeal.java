package jgobeaux.cookingapp_back_end.entities.planning;

import jakarta.persistence.*;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Entity @EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class PlannedMeal {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Recipe recipe;

    LocalDateTime date;

}
