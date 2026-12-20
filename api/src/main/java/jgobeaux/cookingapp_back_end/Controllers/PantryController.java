package jgobeaux.cookingapp_back_end.Controllers;


import jakarta.validation.Valid;
import jgobeaux.cookingapp_back_end.Models.PantryMapper;
import jgobeaux.cookingapp_back_end.Models.Requests.pantry.AddPantryItemRequest;
import jgobeaux.cookingapp_back_end.Models.Requests.pantry.UpdatePantryItemRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.pantry.MissingIngredientResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.pantry.PantryItemResponse;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import jgobeaux.cookingapp_back_end.services.pantry.PantryService;
import jgobeaux.cookingapp_back_end.services.pantry.ShortageService;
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
    private final PantryMapper mapper;
    private final ShortageService shortageService;

    @GetMapping
    public ResponseEntity<List<PantryItemResponse>> getUserPantry(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(mapper.toResponses(pantryService.getStock(user)));
    }

    @PostMapping
    public ResponseEntity<Void> addItemsToPantry(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody List<AddPantryItemRequest> request)
    {

        pantryService.addAllToStock(mapper.toCommands(request), user);

        return   ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> updateItemsInPantry(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody UpdatePantryItemRequest request)
    {
        pantryService.updateItemFromStock(mapper.toCommand(request), user);
        return   ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeItemInPantry(
            @AuthenticationPrincipal User user,
            @PathVariable Long id)
    {
        pantryService.remove(id, user);
        return   ResponseEntity.ok().build();
    }

    @DeleteMapping
    public  ResponseEntity<Void> removeAllItemsInPantry(@AuthenticationPrincipal User user)
    {
        pantryService.clearStock(user);
        return    ResponseEntity.ok().build();
    }

//    @GetMapping("/shortage")
//    public  ResponseEntity<List<MissingIngredientResponse>> getShortagePantry(@AuthenticationPrincipal User user)
//    {
//
//
//        return   ResponseEntity.ok().build();
//    }
}
