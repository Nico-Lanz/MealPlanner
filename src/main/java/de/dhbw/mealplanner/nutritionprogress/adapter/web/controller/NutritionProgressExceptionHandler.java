package de.dhbw.mealplanner.nutritionprogress.adapter.web.controller;

import de.dhbw.mealplanner.nutritiongoal.application.service.NutritionGoalNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = NutritionProgressController.class)
public final class NutritionProgressExceptionHandler {

    @ExceptionHandler(NutritionGoalNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public void handleNutritionGoalNotFound() {
    }
}
