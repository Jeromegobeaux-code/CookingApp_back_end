package jgobeaux.cookingapp_back_end.repositories.pantry;

import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PantryItemRepository extends JpaRepository<PantryItem, Long> {
}
