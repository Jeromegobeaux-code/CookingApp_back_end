package jgobeaux.cookingapp_back_end.Controllers;


import jgobeaux.cookingapp_back_end.services.shoppinglist.ShoppingListService;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@Slf4j
@RequestMapping("/shoppingList")
public class ShoppingListController {

    private final ShoppingListService shoppingListService;

    @GetMapping
    public ResponseEntity<Void> getShoppingList()
    {
        return ResponseEntity.ok().build();
    }

    @PatchMapping
    public ResponseEntity<Void> updateShoppingListItem()
    {
        return  ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteShoppingList(@RequestParam long id)
    {
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOneItem()
    {
        return  ResponseEntity.ok().build();
    }

}
