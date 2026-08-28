package de.dhbw.mealplanner.nutritiongoal.adapter.web.mapper;

import de.dhbw.mealplanner.nutritiongoal.adapter.web.dto.CreateNutritionGoalRequest;
import de.dhbw.mealplanner.nutritiongoal.adapter.web.dto.NutritionGoalResponse;
import de.dhbw.mealplanner.nutritiongoal.adapter.web.dto.UpdateNutritionGoalRequest;
import de.dhbw.mealplanner.nutritiongoal.application.port.in.CreateNutritionGoalCommand;
import de.dhbw.mealplanner.nutritiongoal.application.port.in.UpdateNutritionGoalCommand;
import de.dhbw.mealplanner.nutritiongoal.domain.model.NutritionGoal;
import de.dhbw.mealplanner.nutritiongoal.domain.vo.NutritionTargets;
import org.springframework.stereotype.Component;

@Component
public final class NutritionGoalWebMapper {

    public CreateNutritionGoalCommand toCommand(CreateNutritionGoalRequest request) {
        return new CreateNutritionGoalCommand(
                request.calories(),
                request.protein(),
                request.carbohydrates(),
                request.fat()
        );
    }

    public UpdateNutritionGoalCommand toCommand(UpdateNutritionGoalRequest request) {
        return new UpdateNutritionGoalCommand(
                request.calories(),
                request.protein(),
                request.carbohydrates(),
                request.fat()
        );
    }

    public NutritionGoalResponse toResponse(NutritionGoal nutritionGoal) {
        NutritionTargets targets = nutritionGoal.targets();
        return new NutritionGoalResponse(
                nutritionGoal.id(),
                targets.calories(),
                targets.protein(),
                targets.carbohydrates(),
                targets.fat()
        );
    }
}
