package de.dhbw.mealplanner.nutritionday.adapter.web.controller;

import de.dhbw.mealplanner.food.application.service.FoodNotFoundException;
import de.dhbw.mealplanner.nutritionday.application.service.MealEntryNotFoundException;
import de.dhbw.mealplanner.nutritionday.application.service.NutritionDayAlreadyExistsException;
import de.dhbw.mealplanner.nutritionday.application.service.NutritionDayNotFoundException;
import de.dhbw.mealplanner.recipe.application.service.RecipeNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = NutritionDayController.class)
public final class NutritionDayExceptionHandler {

    @ExceptionHandler(NutritionDayAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public void handleNutritionDayAlreadyExists() {
    }

    @ExceptionHandler({
            NutritionDayNotFoundException.class,
            MealEntryNotFoundException.class,
            FoodNotFoundException.class,
            RecipeNotFoundException.class
    })
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public void handleNotFound() {
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public void handleUnsupportedMealEntrySource() {
    }
}
