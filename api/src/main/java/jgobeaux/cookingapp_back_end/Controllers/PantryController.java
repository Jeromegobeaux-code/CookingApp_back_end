package jgobeaux.cookingapp_back_end.Controllers;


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
public class PantryController {

    private  final PantryService pantryService;

    @GetMapping
    public ResponseEntity<List<PantryItem>> getUserPantry(@AuthenticationPrincipal User user)
    {
        List<PantryItem> items = pantryService.getStockFromPantry(user);
        return  ResponseEntity.ok(items);
    }

    @PostMapping
    public ResponseEntity<Void> addItemsToPantry(@AuthenticationPrincipal User user)
    {
        return   ResponseEntity.ok().build();
    }

    @PatchMapping
    public ResponseEntity<Void> updateItemsInPantry(@AuthenticationPrincipal User user)
    {
        return   ResponseEntity.ok().build();
    }

    @DeleteMapping("/id")
    public ResponseEntity<Void> removeItemInPantry(@AuthenticationPrincipal User user)
    {
        return   ResponseEntity.ok().build();
    }

    @DeleteMapping
    public  ResponseEntity<Void> removeAllItemsInPantry(@AuthenticationPrincipal User user)
    {
        return    ResponseEntity.ok().build();
    }

}
