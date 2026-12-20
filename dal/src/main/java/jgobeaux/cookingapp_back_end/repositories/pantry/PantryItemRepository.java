package jgobeaux.cookingapp_back_end.repositories.pantry;

import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PantryItemRepository extends JpaRepository<PantryItem, Long>
{
    @EntityGraph(attributePaths = {"ingredient", "ingredient.category"})
    List<PantryItem> findByUserId(Long userId);

    Optional<PantryItem> findByIdAndUserId(Long id, Long userId);

    List<PantryItem> findAllByUserIdAndIngredientId(Long userId, Long ingredientId);

    Optional<PantryItem> findByUserIdAndIngredientId(Long userId, Long ingredientId);

    boolean existsByUserIdAndIngredientId(Long userId, Long ingredientId);

    Optional<PantryItem> findByUserIdAndIngredientIdAndExpiration(Long userId, Long ingredientId, LocalDate expiration);

    @Modifying
    @Query("delete from PantryItem p where p.user.id = :userId")
    void deleteAllByUserId(Long userId);

}
