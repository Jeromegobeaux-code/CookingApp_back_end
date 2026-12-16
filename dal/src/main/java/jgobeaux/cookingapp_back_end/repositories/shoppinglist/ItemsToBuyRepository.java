package jgobeaux.cookingapp_back_end.repositories.shoppinglist;

import jgobeaux.cookingapp_back_end.entities.shoppinglist.ItemsToBuy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ItemsToBuyRepository extends JpaRepository<ItemsToBuy,Long>, JpaSpecificationExecutor<ItemsToBuy> {

}
