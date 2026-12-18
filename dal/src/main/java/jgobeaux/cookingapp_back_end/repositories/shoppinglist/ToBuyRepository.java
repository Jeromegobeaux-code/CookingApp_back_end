package jgobeaux.cookingapp_back_end.repositories.shoppinglist;

import jgobeaux.cookingapp_back_end.entities.shoppinglist.ToBuy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface ToBuyRepository extends JpaRepository<ToBuy,Long>, JpaSpecificationExecutor<ToBuy> {

    @Override
    Optional<ToBuy> findById(Long id);

}
