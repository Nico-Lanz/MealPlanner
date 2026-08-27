package de.dhbw.mealplanner.recipe.domain.vo;

public record RecipeName(String name) {

    private static final int MAX_LENGTH = 100;

    public RecipeName {
        if (name == null) {
            throw new IllegalArgumentException("Recipe name must not be null");
        }

        name = name.trim();

        if (name.isEmpty()) {
            throw new IllegalArgumentException("Recipe name must not be empty");
        }
        if (name.length() > MAX_LENGTH) {
            throw new IllegalArgumentException(
                    "Recipe name must not exceed " + MAX_LENGTH + " characters"
            );
        }
    }
}
