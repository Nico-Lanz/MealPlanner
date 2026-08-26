package de.dhbw.mealplanner.food.domain.vo;

public record FoodName(String name) {

    private static final int MAX_LENGTH = 100;

    public FoodName {
        if (name == null) {
            throw new IllegalArgumentException("Food name must not be null");
        }

        name = name.trim();

        if (name.isEmpty()) {
            throw new IllegalArgumentException("Food name must not be empty");
        }

        if (name.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("Food name must not exceed " + MAX_LENGTH + " characters");
        }
    }
}
