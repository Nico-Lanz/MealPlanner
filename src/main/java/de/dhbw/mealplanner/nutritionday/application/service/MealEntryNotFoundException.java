package de.dhbw.mealplanner.nutritionday.application.service;

import java.util.UUID;

public final class MealEntryNotFoundException extends RuntimeException {

    public MealEntryNotFoundException(UUID nutritionDayId, UUID mealEntryId) {
        super("Meal entry " + mealEntryId + " not found in nutrition day " + nutritionDayId);
    }
}
