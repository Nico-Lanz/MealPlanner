package de.dhbw.mealplanner.nutritiongoal.application.service;

public final class NutritionGoalAlreadyExistsException extends RuntimeException {

    public NutritionGoalAlreadyExistsException() {
        super("Nutrition goal already exists");
    }
}
