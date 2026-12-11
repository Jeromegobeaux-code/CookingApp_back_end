package jgobeaux.cookingapp_back_end.repositories;

import jgobeaux.cookingapp_back_end.entities.recipes.IngredientCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredientsCategoryRepository extends JpaRepository<IngredientCategories, Long> {

    IngredientCategories findByName(String name);

}
