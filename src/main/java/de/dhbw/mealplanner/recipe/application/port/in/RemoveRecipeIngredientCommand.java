package de.dhbw.mealplanner.recipe.application.port.in;

import java.util.UUID;

public record RemoveRecipeIngredientCommand(UUID recipeId, UUID ingredientId) {
}
