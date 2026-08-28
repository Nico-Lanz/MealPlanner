package de.dhbw.mealplanner.nutritionprogress.domain.model;

import java.math.BigDecimal;

public record NutritionProgress(
        BigDecimal consumedCalories,
        BigDecimal consumedProtein,
        BigDecimal consumedCarbohydrates,
        BigDecimal consumedFat,
        BigDecimal targetCalories,
        BigDecimal targetProtein,
        BigDecimal targetCarbohydrates,
        BigDecimal targetFat,
        BigDecimal remainingCalories,
        BigDecimal remainingProtein,
        BigDecimal remainingCarbohydrates,
        BigDecimal remainingFat,
        BigDecimal caloriesProgressPercent,
        BigDecimal proteinProgressPercent,
        BigDecimal carbohydratesProgressPercent,
        BigDecimal fatProgressPercent
) {

    public NutritionProgress {
        requireNonNull(
                consumedCalories,
                consumedProtein,
                consumedCarbohydrates,
                consumedFat,
                targetCalories,
                targetProtein,
                targetCarbohydrates,
                targetFat,
                remainingCalories,
                remainingProtein,
                remainingCarbohydrates,
                remainingFat,
                caloriesProgressPercent,
                proteinProgressPercent,
                carbohydratesProgressPercent,
                fatProgressPercent
        );
    }

    private static void requireNonNull(BigDecimal... values) {
        for (BigDecimal value : values) {
            if (value == null) {
                throw new IllegalArgumentException("Nutrition progress values must not be null");
            }
        }
    }
}
