package jgobeaux.cookingapp_back_end.Controllers;


import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jgobeaux.cookingapp_back_end.Models.Requests.ShoppingList.NewToBuyRequest;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.repositories.ingredients.IngredientsRepository;
import jgobeaux.cookingapp_back_end.services.shoppinglist.ShoppingListService;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@Slf4j
@RequestMapping("/shoppingList")
public class ShoppingListController {

    private final ShoppingListService shoppingListService;
    private final IngredientsRepository ingredientsRepository;


    @GetMapping
    public ResponseEntity<Void> getShoppingList()
    {
        return ResponseEntity.ok().build();
    }

    @PostMapping
    public ResponseEntity<Void> addToShoppingList(
            @AuthenticationPrincipal User user,
            @RequestBody NewToBuyRequest request)
    {
        shoppingListService.addToShoppingList(user, ingredientsRepository.findById(request.ingredientId()).orElseThrow(),
                request.quantity());
        return   ResponseEntity.ok().build();
    }

    @PatchMapping
    public ResponseEntity<Void> updateShoppingListItem()
    {
        return  ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteShoppingList(@AuthenticationPrincipal User user)
    {
        shoppingListService.clearShoppingList(user);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOneItem(@AuthenticationPrincipal User user, @PathVariable long id)
    {
        shoppingListService.deleteItemToBuy(id,user);
        return  ResponseEntity.ok().build();
    }

}
