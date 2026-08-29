package de.dhbw.mealplanner.nutritionday.adapter.web.dto;

import de.dhbw.mealplanner.nutritionday.domain.model.MealEntrySourceType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.UUID;

public record AddMealEntryRequest(
        @NotNull UUID sourceId,
        @NotNull MealEntrySourceType sourceType,
        @NotNull @Positive BigDecimal amountInGrams,
        LocalTime consumedAt
) {
}
