package jgobeaux.cookingapp_back_end.repositories.ingredients;

import jgobeaux.cookingapp_back_end.entities.recipes.IngredientCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredientsCategoryRepository extends JpaRepository<IngredientCategory, Long> {

    IngredientCategory findByName(String name);

}
