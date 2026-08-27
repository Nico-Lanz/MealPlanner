package de.dhbw.mealplanner.mealschedule.adapter.web.controller;

import de.dhbw.mealplanner.mealschedule.application.service.MealScheduleAlreadyExistsException;
import de.dhbw.mealplanner.mealschedule.application.service.MealScheduleNotFoundException;
import de.dhbw.mealplanner.mealschedule.application.service.MealSlotNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(assignableTypes = MealScheduleController.class)
public final class MealScheduleExceptionHandler {

    @ExceptionHandler(MealScheduleAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public void handleMealScheduleAlreadyExists() {
    }

    @ExceptionHandler({MealScheduleNotFoundException.class, MealSlotNotFoundException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public void handleNotFound() {
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public void handleInvalidDomainValue() {
    }
}
