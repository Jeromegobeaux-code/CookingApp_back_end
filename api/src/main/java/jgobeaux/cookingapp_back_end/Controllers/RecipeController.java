package jgobeaux.cookingapp_back_end.Controllers;

import jakarta.validation.Valid;
import jgobeaux.cookingapp_back_end.Models.Requests.Recipes.RecipeRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.RecipeDetailsResponse;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.services.recipes.RecipeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeService recipeService;
    //TODO create mapper for DTO

    @GetMapping
    public ResponseEntity<Page<RecipeDetailsResponse>> find(
            @RequestParam(name = "page", required = false, defaultValue = "0") int page,
            @RequestParam(name = "size", required = false, defaultValue = "10") int size,
            @RequestParam Map<String, String> filters
    )
    {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        Page<Recipe> recipes = recipeService.findRecipes(filters, pageable);

        Page<RecipeDetailsResponse> responses = recipes.map(RecipeDetailsResponse::fromEntity);

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecipeDetailsResponse> getById(
            @PathVariable Long id)
    {
        Recipe recipe = recipeService.findById(id);

        RecipeDetailsResponse response= RecipeDetailsResponse.fromEntity(recipe);

        return ResponseEntity.ok(response);
    }


    @PostMapping
    public ResponseEntity<Void> save(
            @Valid @RequestBody RecipeRequest request
    )
    {
        recipeService.save(request.toRecipe());

        return  ResponseEntity.ok().build();
    }


    @PutMapping("/{id}")
    public  ResponseEntity<Void> update(
            @PathVariable long id,
            @Valid @RequestBody RecipeRequest request,
            @AuthenticationPrincipal User user
            )
    {
        Recipe recipe = request.toRecipe();

        recipeService.update(user, id, recipe );
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable long id,
            @AuthenticationPrincipal User user
            ){

        recipeService.delete(user,id);

        return ResponseEntity.noContent().build();
    }


}
