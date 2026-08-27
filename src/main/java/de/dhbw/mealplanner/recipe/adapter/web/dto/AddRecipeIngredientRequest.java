package de.dhbw.mealplanner.recipe.adapter.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record AddRecipeIngredientRequest(
        @NotNull UUID foodId,
        @NotNull @Positive BigDecimal amountInGrams
) {
}
