package de.dhbw.mealplanner.nutritionday.adapter.web.dto;

import de.dhbw.mealplanner.nutritionday.domain.model.MealEntrySourceType;

import java.math.BigDecimal;
import java.util.UUID;

public record MealEntryResponse(
        UUID id,
        UUID sourceId,
        MealEntrySourceType sourceType,
        String name,
        BigDecimal amountInGrams,
        BigDecimal calories,
        BigDecimal protein,
        BigDecimal carbohydrates,
        BigDecimal fat,
        UUID mealSlotId
) {
}
