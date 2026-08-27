package de.dhbw.mealplanner.nutritionday.application.service;

import java.time.LocalDate;
import java.util.UUID;

public final class NutritionDayNotFoundException extends RuntimeException {

    public NutritionDayNotFoundException(UUID id) {
        super("Nutrition day not found: " + id);
    }

    public NutritionDayNotFoundException(LocalDate date) {
        super("Nutrition day not found for date: " + date);
    }
}
