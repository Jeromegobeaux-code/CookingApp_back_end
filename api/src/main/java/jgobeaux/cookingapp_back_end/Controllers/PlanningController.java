package jgobeaux.cookingapp_back_end.Controllers;

import jakarta.validation.Valid;
import jgobeaux.cookingapp_back_end.Models.MealMapper;
import jgobeaux.cookingapp_back_end.Models.Requests.Planning.PlanMealRequest;
import jgobeaux.cookingapp_back_end.Models.Responses.Planning.PlanMealResponse;
import jgobeaux.cookingapp_back_end.entities.auth.User;
import jgobeaux.cookingapp_back_end.entities.planning.PlannedMeal;
import jgobeaux.cookingapp_back_end.services.Planning.PlanningService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/planning")
public class PlanningController {

    //TODO faire le mapper et l'appel des services

    private final PlanningService  planningService;
    private final MealMapper mealMapper;

    @GetMapping
    public ResponseEntity<List<PlanMealResponse>> GetMealsFromTo(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to,
            @AuthenticationPrincipal User user
    )
    {
        return ResponseEntity.ok(mealMapper.toResponses(planningService.getMeals(user, from, to)));
    }

    @PostMapping("/{id}")
    public ResponseEntity<PlanMealResponse> planNewMeal(
            @PathVariable Long id,
            @Valid @RequestBody PlanMealRequest request,
            @AuthenticationPrincipal User user
    )
    {
        PlannedMeal created = planningService.plan(mealMapper.toCommand(request), user);

        return ResponseEntity.created(URI.create("/planning/" + created.getId()))
                .body(mealMapper.toResponse(created));
    }

    @PutMapping("/{id}")
    private ResponseEntity<PlanMealResponse> updateMeal(@PathVariable Long id,
                                                        @Valid @RequestBody PlanMealRequest request,
                                                        @AuthenticationPrincipal User user)
    {
        return ResponseEntity.ok(mealMapper.toResponse(
                planningService.update(id, mealMapper.toCommand(request), user)));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMeal(@PathVariable Long id, @AuthenticationPrincipal User user)
    {

        planningService.delete(id, user);

        return  ResponseEntity.noContent().build();
    }

}
