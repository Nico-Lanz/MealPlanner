package de.dhbw.mealplanner.nutritiongoal.adapter.persistence.mapper;

import de.dhbw.mealplanner.nutritiongoal.adapter.persistence.entity.NutritionGoalJpa;
import de.dhbw.mealplanner.nutritiongoal.domain.model.NutritionGoal;
import de.dhbw.mealplanner.nutritiongoal.domain.vo.NutritionTargets;
import org.springframework.stereotype.Component;

@Component
public final class NutritionGoalJpaMapper {

    public NutritionGoalJpa toJpa(NutritionGoal nutritionGoal) {
        NutritionTargets targets = nutritionGoal.targets();
        return new NutritionGoalJpa(
                nutritionGoal.id(),
                targets.calories(),
                targets.protein(),
                targets.carbohydrates(),
                targets.fat()
        );
    }

    public NutritionGoal toDomain(NutritionGoalJpa nutritionGoalJpa) {
        NutritionTargets targets = new NutritionTargets(
                nutritionGoalJpa.getCalories(),
                nutritionGoalJpa.getProtein(),
                nutritionGoalJpa.getCarbohydrates(),
                nutritionGoalJpa.getFat()
        );
        return NutritionGoal.rehydrate(nutritionGoalJpa.getId(), targets);
    }
}
