package jgobeaux.cookingapp_back_end.repositories.ingredients;

import jgobeaux.cookingapp_back_end.entities.recipes.Ingredients;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface IngredientsRepository extends JpaRepository<Ingredients, Long>, JpaSpecificationExecutor<Ingredients> {


}
