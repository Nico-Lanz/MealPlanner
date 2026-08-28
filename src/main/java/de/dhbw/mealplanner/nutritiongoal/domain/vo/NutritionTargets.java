package de.dhbw.mealplanner.nutritiongoal.domain.vo;

import java.math.BigDecimal;

public record NutritionTargets(
        BigDecimal calories,
        BigDecimal protein,
        BigDecimal carbohydrates,
        BigDecimal fat
) {

    public NutritionTargets {
        requireNonNegative(calories, "Calories");
        requireNonNegative(protein, "Protein");
        requireNonNegative(carbohydrates, "Carbohydrates");
        requireNonNegative(fat, "Fat");
    }

    private static void requireNonNegative(BigDecimal value, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " target must not be null");
        }
        if (value.signum() < 0) {
            throw new IllegalArgumentException(fieldName + " target must not be negative");
        }
    }
}
