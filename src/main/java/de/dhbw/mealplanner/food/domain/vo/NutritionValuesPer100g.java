package de.dhbw.mealplanner.food.domain.vo;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record NutritionValuesPer100g(
        BigDecimal calories,
        BigDecimal protein,
        BigDecimal carbohydrates,
        BigDecimal fat
) {

    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);
    private static final int RESULT_SCALE = 2;
    private static final RoundingMode RESULT_ROUNDING_MODE = RoundingMode.HALF_UP;

    public NutritionValuesPer100g {
        requireNonNegative(calories, "Calories");
        requireNonNegative(protein, "Protein");
        requireNonNegative(carbohydrates, "Carbohydrates");
        requireNonNegative(fat, "Fat");
    }

    public AbsoluteNutritionValues scaleTo(FoodAmount amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Food amount must not be null");
        }

        return new AbsoluteNutritionValues(
                scale(calories, amount),
                scale(protein, amount),
                scale(carbohydrates, amount),
                scale(fat, amount)
        );
    }

    private static BigDecimal scale(BigDecimal value, FoodAmount amount) {
        return value.multiply(amount.grams())
                .divide(ONE_HUNDRED, RESULT_SCALE, RESULT_ROUNDING_MODE);
    }

    private static void requireNonNegative(BigDecimal value, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " must not be null");
        }
        if (value.signum() < 0) {
            throw new IllegalArgumentException(fieldName + " must not be negative");
        }
    }
}
