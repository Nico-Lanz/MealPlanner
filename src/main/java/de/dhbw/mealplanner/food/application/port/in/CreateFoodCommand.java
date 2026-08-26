package de.dhbw.mealplanner.food.application.port.in;

import java.math.BigDecimal;

public record CreateFoodCommand(
        String name,
        BigDecimal calories,
        BigDecimal protein,
        BigDecimal carbohydrates,
        BigDecimal fat
) {
}
