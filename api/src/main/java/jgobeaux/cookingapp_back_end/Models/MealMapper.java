package jgobeaux.cookingapp_back_end.Models;

import jgobeaux.cookingapp_back_end.Models.Requests.Planning.PlanMealRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.Planning.PlanMealResponse;
import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.models.PlanMealCommand;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        uses = RecipeMapper.class,
        unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface MealMapper {

    // ---------------------------------------------------------------
    // DTO -> BLL (le service transforme ensuite la commande en entités)
    // ---------------------------------------------------------------

    PlanMealCommand toCommand(PlanMealRequest request);

    // ---------------------------------------------------------------
    // Entité -> DTO
    // ---------------------------------------------------------------

    PlanMealResponse toResponse(PlannedMeal meal);

    List<PlanMealResponse> toResponses(List<PlannedMeal> meals);

}
