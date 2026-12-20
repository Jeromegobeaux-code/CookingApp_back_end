package jgobeaux.cookingapp_back_end.repositories.shoppinglist;

import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.entities.shoppinglist.ToBuy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ToBuyRepository extends JpaRepository<ToBuy,Long>, JpaSpecificationExecutor<ToBuy> {

    @Override
    Optional<ToBuy> findById(Long id);

    Optional<ToBuy> findByUserAndIngredient(User user, Ingredient ingredient);

    @Modifying
    @Query("delete from ToBuy t where t.user.id = :userId")
    void deleteAllByUserId(@Param("userId") Long userId);
}
