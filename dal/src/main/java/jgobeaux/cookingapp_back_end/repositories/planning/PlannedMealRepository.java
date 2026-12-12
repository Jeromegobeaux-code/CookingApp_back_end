package jgobeaux.cookingapp_back_end.repositories.planning;

import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.enums.MealType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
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

}
