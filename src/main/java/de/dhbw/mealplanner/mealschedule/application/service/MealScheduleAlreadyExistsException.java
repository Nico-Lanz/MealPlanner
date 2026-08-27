package de.dhbw.mealplanner.mealschedule.application.service;

public final class MealScheduleAlreadyExistsException extends RuntimeException {

    public MealScheduleAlreadyExistsException() {
        super("Meal schedule already exists");
    }
}
