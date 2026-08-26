package de.dhbw.mealplanner.food.adapter.web.controller;

import de.dhbw.mealplanner.food.application.service.FoodAlreadyExistsException;
import de.dhbw.mealplanner.food.application.service.FoodNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = FoodController.class)
public final class FoodExceptionHandler {

    @ExceptionHandler(FoodAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public void handleFoodAlreadyExists() {
    }

    @ExceptionHandler(FoodNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public void handleFoodNotFound() {
    }
}
