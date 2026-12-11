package jgobeaux.cookingapp_back_end.repositories;

import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface PlannedMealRepository extends JpaRepository<PlannedMeal, Long> {

    PlannedMeal findByDate(LocalDate date);

}
