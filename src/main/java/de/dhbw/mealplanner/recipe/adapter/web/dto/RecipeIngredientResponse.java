package de.dhbw.mealplanner.recipe.adapter.web.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record RecipeIngredientResponse(
        UUID id,
        UUID foodId,
        BigDecimal amountInGrams
) {
}
