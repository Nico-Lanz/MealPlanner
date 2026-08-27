package de.dhbw.mealplanner.mealschedule.application.service;

public final class MealScheduleNotFoundException extends RuntimeException {

    public MealScheduleNotFoundException() {
        super("Meal schedule not found");
    }
}
