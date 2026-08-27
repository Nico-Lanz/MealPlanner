package de.dhbw.mealplanner.recipe.adapter.web.controller;

import de.dhbw.mealplanner.food.application.service.FoodNotFoundException;
import de.dhbw.mealplanner.recipe.application.service.RecipeAlreadyExistsException;
import de.dhbw.mealplanner.recipe.application.service.RecipeIngredientNotFoundException;
import de.dhbw.mealplanner.recipe.application.service.RecipeNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = RecipeController.class)
public final class RecipeExceptionHandler {

    @ExceptionHandler(RecipeAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public void handleRecipeAlreadyExists() {
    }

    @ExceptionHandler({
            RecipeNotFoundException.class,
            RecipeIngredientNotFoundException.class,
            FoodNotFoundException.class
    })
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public void handleNotFound() {
    }
}
