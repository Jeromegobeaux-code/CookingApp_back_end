package jgobeaux.cookingapp_back_end.Controllers;


import jgobeaux.cookingapp_back_end.Models.Requests.pantry.AddPantryItemRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.pantry.MissingIngredientResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.pantry.PantryItemResponse;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import jgobeaux.cookingapp_back_end.services.pantry.PantryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/pantry")
public class PantryController {

    private  final PantryService pantryService;

    @GetMapping
    public ResponseEntity<PantryItemResponse> getUserPantry(@AuthenticationPrincipal User user)
    {
        PantryItemResponse response = new PantryItemResponse();
        List<PantryItem> items = pantryService.getStock(user);
        return  ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Void> addItemsToPantry(
            @AuthenticationPrincipal User user,
            @RequestBody AddPantryItemRequest request)
    {



        return   ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> updateItemsInPantry(@AuthenticationPrincipal User user)
    {
        return   ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeItemInPantry(@AuthenticationPrincipal User user)
    {
        return   ResponseEntity.ok().build();
    }

    @DeleteMapping
    public  ResponseEntity<Void> removeAllItemsInPantry(@AuthenticationPrincipal User user)
    {
        return    ResponseEntity.ok().build();
    }

    @GetMapping("/shortage")
    public  ResponseEntity<MissingIngredientResponse> getShortagePantry(@AuthenticationPrincipal User user)
    {
      return   ResponseEntity.ok().build();
    }
}
