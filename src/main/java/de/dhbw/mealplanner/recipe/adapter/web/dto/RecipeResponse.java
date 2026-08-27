package de.dhbw.mealplanner.recipe.adapter.web.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record RecipeResponse(
        UUID id,
        String name,
        List<RecipeIngredientResponse> ingredients,
        BigDecimal totalWeightInGrams,
        BigDecimal totalCalories,
        BigDecimal totalProtein,
        BigDecimal totalCarbohydrates,
        BigDecimal totalFat
) {
}
