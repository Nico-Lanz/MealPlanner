package de.dhbw.mealplanner.nutritionday.adapter.web.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record NutritionDayResponse(
        UUID id,
        LocalDate date,
        List<MealEntryResponse> entries,
        BigDecimal totalCalories,
        BigDecimal totalProtein,
        BigDecimal totalCarbohydrates,
        BigDecimal totalFat
) {
}
