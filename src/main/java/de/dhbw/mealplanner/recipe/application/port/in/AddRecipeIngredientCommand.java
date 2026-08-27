package de.dhbw.mealplanner.recipe.application.port.in;

import java.math.BigDecimal;
import java.util.UUID;

public record AddRecipeIngredientCommand(
        UUID recipeId,
        UUID foodId,
        BigDecimal amountInGrams
) {
}
