package de.dhbw.mealplanner.food.domain.vo;

import java.math.BigDecimal;

public record AbsoluteNutritionValues(
        BigDecimal calories,
        BigDecimal protein,
        BigDecimal carbohydrates,
        BigDecimal fat
) {

    public AbsoluteNutritionValues {
        requireNonNegative(calories, "Calories");
        requireNonNegative(protein, "Protein");
        requireNonNegative(carbohydrates, "Carbohydrates");
        requireNonNegative(fat, "Fat");
    }

    public AbsoluteNutritionValues add(AbsoluteNutritionValues other) {
        if (other == null) {
            throw new IllegalArgumentException("Nutrition values must not be null");
        }

        return new AbsoluteNutritionValues(
                calories.add(other.calories),
                protein.add(other.protein),
                carbohydrates.add(other.carbohydrates),
                fat.add(other.fat)
        );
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
