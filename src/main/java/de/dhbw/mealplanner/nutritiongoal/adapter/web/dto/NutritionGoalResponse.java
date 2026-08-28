package de.dhbw.mealplanner.nutritiongoal.adapter.web.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record NutritionGoalResponse(
        UUID id,
        BigDecimal calories,
        BigDecimal protein,
        BigDecimal carbohydrates,
        BigDecimal fat
) {
}
