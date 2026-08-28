package de.dhbw.mealplanner.nutritiongoal.application.port.out;

import de.dhbw.mealplanner.nutritiongoal.domain.model.NutritionGoal;

import java.util.Optional;

public interface INutritionGoalRepositoryPort {

    NutritionGoal save(NutritionGoal nutritionGoal);

    Optional<NutritionGoal> findCurrent();

    void deleteCurrent();
}
