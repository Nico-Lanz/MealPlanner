package de.dhbw.mealplanner.recipe.application.port.in;

import java.util.UUID;

public record RenameRecipeCommand(UUID recipeId, String name) {
}
