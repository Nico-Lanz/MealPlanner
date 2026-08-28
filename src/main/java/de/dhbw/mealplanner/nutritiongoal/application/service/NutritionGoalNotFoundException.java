package de.dhbw.mealplanner.nutritiongoal.application.service;

public final class NutritionGoalNotFoundException extends RuntimeException {

    public NutritionGoalNotFoundException() {
        super("Nutrition goal not found");
    }
}
