package de.dhbw.mealplanner.nutritionday.application.port.in;

import de.dhbw.mealplanner.nutritionday.domain.model.MealEntrySourceType;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.UUID;

public record AddMealEntryCommand(
        UUID nutritionDayId,
        UUID sourceId,
        MealEntrySourceType sourceType,
        String name,
        BigDecimal amountInGrams,
        LocalTime consumedAt
) {
}
