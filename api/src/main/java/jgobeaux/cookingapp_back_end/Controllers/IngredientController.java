package jgobeaux.cookingapp_back_end.Controllers;

import jgobeaux.cookingapp_back_end.Models.Responses.ingredients.GetIngredientResponse;
import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.services.ingredient.IngredientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/ingredients")
@RequiredArgsConstructor
public class IngredientController {

    private  final IngredientService ingredientService;

    @GetMapping
    public ResponseEntity<Page<GetIngredientResponse>> getIngredients(
            @RequestParam(name = "page", required = false, defaultValue = "0") int page,
            @RequestParam(name = "size", required = false, defaultValue = "25") int size,
            @RequestParam Map<String, String> params
    )
    {
        Pageable pageable = PageRequest.of(page, size);

        Page<Ingredient> ingredients = ingredientService.getIngredients(params, pageable);

        Page<GetIngredientResponse> responses = ingredients.map(GetIngredientResponse::fromIngredient);

        return   ResponseEntity.ok(responses);
    }

}
