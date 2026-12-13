package jgobeaux.cookingapp_back_end.repositories.pantry;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.pantry.Pantry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PantryRepository extends JpaRepository<Pantry, Long> {

    Pantry findPantryById(long id);

    Pantry findPantryByOwner(User owner);

}
