package de.dhbw.mealplanner.food.adapter.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record UpdateFoodRequest(
        @NotBlank @Size(max = 100) String name,
        @NotNull @PositiveOrZero BigDecimal calories,
        @NotNull @PositiveOrZero BigDecimal protein,
        @NotNull @PositiveOrZero BigDecimal carbohydrates,
        @NotNull @PositiveOrZero BigDecimal fat
) {
}
