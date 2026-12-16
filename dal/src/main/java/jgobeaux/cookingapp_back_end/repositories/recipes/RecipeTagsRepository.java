package jgobeaux.cookingapp_back_end.repositories.recipes;

import jgobeaux.cookingapp_back_end.entities.recipes.RecipeTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecipeTagsRepository extends JpaRepository<RecipeTag, Long> {

}
