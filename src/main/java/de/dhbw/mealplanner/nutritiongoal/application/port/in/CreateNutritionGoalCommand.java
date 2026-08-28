package de.dhbw.mealplanner.nutritiongoal.application.port.in;

import java.math.BigDecimal;

public record CreateNutritionGoalCommand(
        BigDecimal calories,
        BigDecimal protein,
        BigDecimal carbohydrates,
        BigDecimal fat
) {
}
