package de.dhbw.mealplanner.nutritiongoal.adapter.web.controller;

import de.dhbw.mealplanner.nutritiongoal.adapter.web.dto.CreateNutritionGoalRequest;
import de.dhbw.mealplanner.nutritiongoal.adapter.web.dto.NutritionGoalResponse;
import de.dhbw.mealplanner.nutritiongoal.adapter.web.dto.UpdateNutritionGoalRequest;
import de.dhbw.mealplanner.nutritiongoal.adapter.web.mapper.NutritionGoalWebMapper;
import de.dhbw.mealplanner.nutritiongoal.application.port.in.INutritionGoalUseCases;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/nutrition-goal")
public final class NutritionGoalController {

    private final INutritionGoalUseCases nutritionGoalUseCases;
    private final NutritionGoalWebMapper mapper;

    public NutritionGoalController(
            INutritionGoalUseCases nutritionGoalUseCases,
            NutritionGoalWebMapper mapper
    ) {
        this.nutritionGoalUseCases = nutritionGoalUseCases;
        this.mapper = mapper;
    }

    @GetMapping
    public NutritionGoalResponse getCurrentNutritionGoal() {
        return mapper.toResponse(nutritionGoalUseCases.getCurrentNutritionGoal());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NutritionGoalResponse createNutritionGoal(
            @Valid @RequestBody CreateNutritionGoalRequest request
    ) {
        return mapper.toResponse(
                nutritionGoalUseCases.createNutritionGoal(mapper.toCommand(request))
        );
    }

    @PutMapping
    public NutritionGoalResponse updateNutritionGoal(
            @Valid @RequestBody UpdateNutritionGoalRequest request
    ) {
        return mapper.toResponse(
                nutritionGoalUseCases.updateNutritionGoal(mapper.toCommand(request))
        );
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCurrentNutritionGoal() {
        nutritionGoalUseCases.deleteCurrentNutritionGoal();
    }
}
