package de.dhbw.mealplanner.recipe.application.service;

import java.util.UUID;

public final class RecipeIngredientNotFoundException extends RuntimeException {

    public RecipeIngredientNotFoundException(UUID recipeId, UUID ingredientId) {
        super("Recipe ingredient " + ingredientId + " not found in recipe " + recipeId);
    }
}
