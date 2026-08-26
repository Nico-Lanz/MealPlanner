package de.dhbw.mealplanner.nutritionday.application.service;

import java.time.LocalDate;

public final class NutritionDayAlreadyExistsException extends RuntimeException {

    public NutritionDayAlreadyExistsException(LocalDate date) {
        super("Nutrition day already exists for date: " + date);
    }
}
