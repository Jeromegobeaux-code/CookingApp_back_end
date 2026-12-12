package jgobeaux.cookingapp_back_end.entities.planning;

import jakarta.persistence.*;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.enums.MealType;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Entity @EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@Table(name = "planned_meal",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_planned_meal_user_date_type",
                columnNames = {"user_id", "meal_date", "meal_type"}))
public class PlannedMeal {

    @Id @EqualsAndHashCode.Include
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;

    @Setter
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "recipe_id", nullable = false)
    private Recipe recipe;

    @Setter
    @Column(name = "meal_date", nullable = false)   // "date" est un mot réservé SQL : on évite
    private LocalDate date;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(name = "meal_type", nullable = false, length = 10)
    private MealType mealType;

    public PlannedMeal(User user, Recipe recipe, LocalDate date, MealType type) {
        this.recipe = recipe;
        this.date = date;
        this.mealType = type;
        this.user = user;
    }

}
