package de.dhbw.mealplanner.mealschedule.domain.vo;

public record MealSlotName(String name) {

    private static final int MAX_LENGTH = 50;

    public MealSlotName {
        if (name == null) {
            throw new IllegalArgumentException("Meal slot name must not be null");
        }

        name = name.trim();

        if (name.isEmpty()) {
            throw new IllegalArgumentException("Meal slot name must not be empty");
        }
        if (name.length() > MAX_LENGTH) {
            throw new IllegalArgumentException(
                    "Meal slot name must not exceed " + MAX_LENGTH + " characters"
            );
        }
    }
}
