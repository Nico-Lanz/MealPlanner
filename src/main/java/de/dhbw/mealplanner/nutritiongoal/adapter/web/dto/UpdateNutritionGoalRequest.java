package de.dhbw.mealplanner.nutritiongoal.adapter.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record UpdateNutritionGoalRequest(
        @NotNull @PositiveOrZero BigDecimal calories,
        @NotNull @PositiveOrZero BigDecimal protein,
        @NotNull @PositiveOrZero BigDecimal carbohydrates,
        @NotNull @PositiveOrZero BigDecimal fat
) {
}
