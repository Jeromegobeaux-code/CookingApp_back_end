package jgobeaux.cookingapp_back_end.Controllers;

import jgobeaux.cookingapp_back_end.services.Planning.PlanningService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/planning")
public class PlanningController {

    private final PlanningService  planningService;

    @PostMapping()
    public ResponseEntity<Void> planNewMeal()
    {
        return   ResponseEntity.ok().build();
    }




}
