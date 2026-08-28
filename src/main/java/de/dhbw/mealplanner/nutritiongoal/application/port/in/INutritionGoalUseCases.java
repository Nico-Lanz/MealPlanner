package de.dhbw.mealplanner.nutritiongoal.application.port.in;

import de.dhbw.mealplanner.nutritiongoal.domain.model.NutritionGoal;

public interface INutritionGoalUseCases {

    NutritionGoal getCurrentNutritionGoal();

    NutritionGoal createNutritionGoal(CreateNutritionGoalCommand command);

    NutritionGoal updateNutritionGoal(UpdateNutritionGoalCommand command);

    void deleteCurrentNutritionGoal();
}
