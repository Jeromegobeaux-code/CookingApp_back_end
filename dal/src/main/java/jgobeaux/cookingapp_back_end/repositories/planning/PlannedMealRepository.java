package jgobeaux.cookingapp_back_end.repositories.planning;

import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.enums.MealType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PlannedMealRepository extends JpaRepository<PlannedMeal, Long> {

    @EntityGraph(attributePaths = {"recipe", "recipe.author", "recipe.tags"})
    List<PlannedMeal> findByUserIdAndDateBetween(Long userId, LocalDate from, LocalDate to);

    boolean existsByUserIdAndDateAndMealType(Long userId, LocalDate date, MealType type);

    Optional<PlannedMeal> findByIdAndUserId(Long id, Long userId);

    boolean existsByRecipeId(Long id);

//    @EntityGraph(attributePaths = {"recipe", "recipe.ingredients", "recipe.ingredients.ingredient"})
//    @Query("select m from PlannedMeal m where m.user.id = :userId and m.date between :from and :to")
//    List<PlannedMeal> findWithIngredients(Long userId, LocalDate from, LocalDate to);

    @Query("""
        SELECT DISTINCT pm
        FROM PlannedMeal pm
        JOIN pm.recipe r
        JOIN r.ingredients ri
        WHERE pm.user.id = :userId
          AND ri.ingredient.id = :ingredientId
        ORDER BY pm.date
        """)
    List<PlannedMeal> findByUserAndIngredient(@Param("userId") Long userId,
                                              @Param("ingredientId") Long ingredientId);

}
