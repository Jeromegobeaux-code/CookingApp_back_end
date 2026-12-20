package jgobeaux.cookingapp_back_end.repositories.ingredients;

import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface IngredientsRepository extends JpaRepository<Ingredient, Long>, JpaSpecificationExecutor<Ingredient> {

    Ingredient findByName(String name);

    @Override
    Optional<Ingredient> findById(Long aLong);
}
