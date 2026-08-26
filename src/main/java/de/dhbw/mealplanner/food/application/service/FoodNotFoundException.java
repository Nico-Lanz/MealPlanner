package de.dhbw.mealplanner.food.application.service;

import java.util.UUID;

public final class FoodNotFoundException extends RuntimeException {

    public FoodNotFoundException(UUID id) {
        super("Food not found: " + id);
    }
}
