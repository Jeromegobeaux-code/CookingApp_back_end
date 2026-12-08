package jgobeaux.cookingapp_back_end.repositories;

import jgobeaux.cookingapp_back_end.entities.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipeRepository extends JpaRepository<Recipe,Long> {

}
