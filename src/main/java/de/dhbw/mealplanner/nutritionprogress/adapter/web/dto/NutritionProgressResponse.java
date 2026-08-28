package de.dhbw.mealplanner.nutritionprogress.adapter.web.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record NutritionProgressResponse(
        LocalDate date,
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
}
