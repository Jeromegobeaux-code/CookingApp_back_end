package jgobeaux.cookingapp_back_end.services.ingredient;

import jgobeaux.cookingapp_back_end.entities.recipes.Ingredient;
import jgobeaux.cookingapp_back_end.repositories.ingredients.IngredientsRepository;
import jgobeaux.cookingapp_back_end.specifications.SearchSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class IngredientServiceImpl implements IngredientService{

    private  final IngredientsRepository ingredientsRepository;

    @Override
    public Page<Ingredient> getIngredients(Map<String, String> params, Pageable pageable) {
        Specification<Ingredient> spec = Specification.allOf(
                SearchSpecification.search(params)
        );

        return ingredientsRepository.findAll(spec, pageable);
    }
}
