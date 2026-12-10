package jgobeaux.cookingapp_back_end.Controllers;

import jakarta.validation.Valid;
import jgobeaux.cookingapp_back_end.Models.Requests.Recipes.NewRecipeRequest;
import jgobeaux.cookingapp_back_end.Models.Requests.Recipes.UpdatedRecipeRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.RecipeResponse;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.services.recipes.RecipeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeService recipeService;


    @GetMapping
    public ResponseEntity<Page<RecipeResponse>> find(
            @RequestParam(name = "page", required = false, defaultValue = "0") int page,
            @RequestParam(name = "size", required = false, defaultValue = "10") int size,
            @RequestParam Map<String, String> filters
    )
    {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        Page<Recipe> recipes = recipeService.findRecipes(filters, pageable);

        Page<RecipeResponse> responses = recipes.map(RecipeResponse::fromEntity);

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecipeResponse> getById(
            @PathVariable Long id)
    {
        Recipe recipe = recipeService.findById(id);

        RecipeResponse response=RecipeResponse.fromEntity(recipe);

        return ResponseEntity.ok(response);
    }


    @PostMapping
    public ResponseEntity<Void> save(
            @Valid @RequestBody NewRecipeRequest request
    )
    {
        recipeService.save(request.toRecipe());

        return  ResponseEntity.ok().build();
    }


    @PutMapping
    public  ResponseEntity<Void> update(
            @Valid @RequestBody UpdatedRecipeRequest request
            )
    {
        recipeService.save(request.toRecipe());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable long id
    ){
        recipeService.delete(id);

        return ResponseEntity.noContent().build();
    }


}
