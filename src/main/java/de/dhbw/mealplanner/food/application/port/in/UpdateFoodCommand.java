package de.dhbw.mealplanner.food.application.port.in;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateFoodCommand(
        UUID id,
        String name,
        BigDecimal calories,
        BigDecimal protein,
        BigDecimal carbohydrates,
        BigDecimal fat
) {
}
