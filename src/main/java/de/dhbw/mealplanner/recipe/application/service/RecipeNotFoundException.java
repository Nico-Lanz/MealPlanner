package de.dhbw.mealplanner.recipe.application.service;

import java.util.UUID;

public final class RecipeNotFoundException extends RuntimeException {

    public RecipeNotFoundException(UUID id) {
        super("Recipe not found: " + id);
    }
}
