package de.dhbw.mealplanner.mealschedule.application.service;

import java.util.UUID;

public final class MealSlotNotFoundException extends RuntimeException {

    public MealSlotNotFoundException(UUID id) {
        super("Meal slot not found: " + id);
    }
}
