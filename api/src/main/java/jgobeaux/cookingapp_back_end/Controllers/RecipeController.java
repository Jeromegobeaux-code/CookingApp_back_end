package jgobeaux.cookingapp_back_end.Controllers;

import jakarta.validation.Valid;
import jgobeaux.cookingapp_back_end.Models.RecipeMapper;
import jgobeaux.cookingapp_back_end.Models.Requests.Recipes.RecipeRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.RecipeDetailsResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.RecipeSummaryResponse;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.repositories.RecipeRepository;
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

import java.net.URI;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeService recipeService;
    private final RecipeMapper recipeMapper;

    //TODO recreate mapper for DTO

    @GetMapping
    public ResponseEntity<Page<RecipeSummaryResponse>> find(
            @RequestParam(name = "page", required = false, defaultValue = "0") int page,
            @RequestParam(name = "size", required = false, defaultValue = "10") int size,
            @RequestParam Map<String, String> filters
    )
    {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        Page<RecipeSummaryResponse> responses = recipeService.findRecipes(filters, pageable)
                .map(recipeMapper::toSummary);

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecipeDetailsResponse> getById(
            @PathVariable Long id)
    {
        return ResponseEntity.ok(recipeMapper.toDetail(recipeService.findById(id)));
    }


    @PostMapping
    public ResponseEntity<RecipeDetailsResponse> save(
            @Valid @RequestBody RecipeRequest request,
             @AuthenticationPrincipal User user
    )
    {
        Recipe created = recipeService.create(recipeMapper.toCommand(request), user);

        return ResponseEntity
                .created(URI.create("/recipes/" + created.getId()))
                .body(recipeMapper.toDetail(created));
    }


    @PutMapping("/{id}")
    public  ResponseEntity<RecipeDetailsResponse> update(
            @PathVariable long id,
            @Valid @RequestBody RecipeRequest request,
            @AuthenticationPrincipal User user
            )
    {
        Recipe updated = recipeService.update(id, recipeMapper.toCommand(request), user);

        return ResponseEntity.ok(recipeMapper.toDetail(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, @AuthenticationPrincipal User user) {
        recipeService.delete(id, user);
        return ResponseEntity.noContent().build();
    }


}
