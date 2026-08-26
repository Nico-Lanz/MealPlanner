package de.dhbw.mealplanner.food.application.service;

import de.dhbw.mealplanner.food.domain.vo.FoodName;

public final class FoodAlreadyExistsException extends RuntimeException {

    public FoodAlreadyExistsException(FoodName name) {
        super("Food name already exists: " + name.name());
    }
}
