package jgobeaux.cookingapp_back_end.Models;

import jgobeaux.cookingapp_back_end.Models.Requests.Recipes.IngredientLineRequest;
import jgobeaux.cookingapp_back_end.Models.Requests.Recipes.RecipeRequest;
import jgobeaux.cookingapp_back_end.Models.Requests.Recipes.StepRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.AuthorResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.IngredientLineResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.RecipeDetailsResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.RecipeSummaryResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.StepResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.Recipes.TagsResponse;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.recipes.Recipe;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeIngredient;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeStep;
import jgobeaux.cookingapp_back_end.entities.recipes.RecipeTags;
import jgobeaux.cookingapp_back_end.models.RecipeCommand;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.Comparator;
import java.util.List;
import java.util.Set;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface RecipeMapper {

    // ---------------------------------------------------------------
    // DTO -> BLL (le service transforme ensuite la commande en entités)
    // ---------------------------------------------------------------

    RecipeCommand toCommand(RecipeRequest request);

    // utilisée automatiquement pour List<IngredientLineRequest> -> List<RecipeCommand.IngredientLine>
    RecipeCommand.IngredientLine toLine(IngredientLineRequest line);

    // utilisée automatiquement pour List<StepRequest> -> List<String>
    default String toInstruction(StepRequest step) {
        return step.instruction();
    }

    // ---------------------------------------------------------------
    // Entité -> DTO
    // ---------------------------------------------------------------

    @Mapping(target = "totalTime", expression = "java(recipe.getPreparationTime() + recipe.getCookingTime())")
    RecipeSummaryResponse toSummary(Recipe recipe);

    @Mapping(target = "totalTime", expression = "java(recipe.getPreparationTime() + recipe.getCookingTime())")
    RecipeDetailsResponse toDetail(Recipe recipe);

    AuthorResponse toAuthor(User user);

    TagsResponse toTag(RecipeTags tag);

    StepResponse toStep(RecipeStep step);

    @Mapping(target = "ingredientId", source = "ingredient.id")
    @Mapping(target = "name", source = "ingredient.name")
    IngredientLineResponse toIngredientLine(RecipeIngredient line);

    
    default List<TagsResponse> toTags(Set<RecipeTags> tags) {
        return tags.stream()
                .sorted(Comparator.comparing(RecipeTags::getName))
                .map(this::toTag)
                .toList();
    }
}
