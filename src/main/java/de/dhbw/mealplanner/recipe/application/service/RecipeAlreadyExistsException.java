package de.dhbw.mealplanner.recipe.application.service;

import de.dhbw.mealplanner.recipe.domain.vo.RecipeName;

public final class RecipeAlreadyExistsException extends RuntimeException {

    public RecipeAlreadyExistsException(RecipeName name) {
        super("Recipe name already exists: " + name.name());
    }
}
