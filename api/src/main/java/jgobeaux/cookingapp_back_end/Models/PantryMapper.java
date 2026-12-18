package jgobeaux.cookingapp_back_end.Models;

import jgobeaux.cookingapp_back_end.Models.Requests.pantry.AddPantryItemRequest;
import jgobeaux.cookingapp_back_end.Models.Requests.pantry.UpdatePantryItemRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.pantry.MissingIngredientResponse;
import jgobeaux.cookingapp_back_end.Models.Responses.pantry.PantryItemResponse;
import jgobeaux.cookingapp_back_end.entities.pantry.PantryItem;
import jgobeaux.cookingapp_back_end.models.AddPantryItemCommand;
import jgobeaux.cookingapp_back_end.models.MissingIngredient;
import jgobeaux.cookingapp_back_end.models.UpdatePantryItemCommand;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface PantryMapper {

    // DTO -> BLL
    AddPantryItemCommand toCommand(AddPantryItemRequest request);

    List<AddPantryItemCommand> toCommands(List<AddPantryItemRequest> requests);

    UpdatePantryItemCommand toCommand(UpdatePantryItemRequest request);

    // Entité -> DTO
    @Mapping(target = "ingredientId", source = "ingredient.id")
    @Mapping(target = "ingredientName", source = "ingredient.name")
    @Mapping(target = "category", source = "ingredient.category.name")
    @Mapping(target = "unit", source = "ingredient.unit")
    @Mapping(target = "expirationDate", source = "expiration")
    PantryItemResponse toResponse(PantryItem item);

    List<PantryItemResponse> toResponses(List<PantryItem> items);

    @Mapping(target = "ingredientId", source = "ingredient.id")
    @Mapping(target = "name", source = "ingredient.name")
    @Mapping(target = "quantity", source = "quantity")
    @Mapping(target = "unit", source = "ingredient.unit")
    MissingIngredientResponse toResponse(MissingIngredient missing);

    List<MissingIngredientResponse> toMissingResponses(List<MissingIngredient> missing);
}
