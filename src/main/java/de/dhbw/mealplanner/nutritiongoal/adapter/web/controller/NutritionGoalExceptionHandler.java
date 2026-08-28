package de.dhbw.mealplanner.nutritiongoal.adapter.web.controller;

import de.dhbw.mealplanner.nutritiongoal.application.service.NutritionGoalAlreadyExistsException;
import de.dhbw.mealplanner.nutritiongoal.application.service.NutritionGoalNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = NutritionGoalController.class)
public final class NutritionGoalExceptionHandler {

    @ExceptionHandler(NutritionGoalAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public void handleNutritionGoalAlreadyExists() {
    }

    @ExceptionHandler(NutritionGoalNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public void handleNutritionGoalNotFound() {
    }
}
