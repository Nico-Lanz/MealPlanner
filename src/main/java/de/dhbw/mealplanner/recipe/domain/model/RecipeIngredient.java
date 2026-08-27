package de.dhbw.mealplanner.recipe.domain.model;

import de.dhbw.mealplanner.food.domain.vo.FoodAmount;

import java.util.UUID;

public final class RecipeIngredient {

    private final UUID id;
    private final UUID foodId;
    private final FoodAmount amount;

    private RecipeIngredient(UUID id, UUID foodId, FoodAmount amount) {
        if (id == null) {
            throw new IllegalArgumentException("Recipe ingredient id must not be null");
        }
        if (foodId == null) {
            throw new IllegalArgumentException("Recipe ingredient food id must not be null");
        }
        if (amount == null) {
            throw new IllegalArgumentException("Recipe ingredient amount must not be null");
        }

        this.id = id;
        this.foodId = foodId;
        this.amount = amount;
    }

    public static RecipeIngredient createNew(UUID foodId, FoodAmount amount) {
        return new RecipeIngredient(UUID.randomUUID(), foodId, amount);
    }

    public static RecipeIngredient rehydrate(UUID id, UUID foodId, FoodAmount amount) {
        return new RecipeIngredient(id, foodId, amount);
    }

    public UUID id() {
        return id;
    }

    public UUID foodId() {
        return foodId;
    }

    public FoodAmount amount() {
        return amount;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof RecipeIngredient ingredient)) {
            return false;
        }
        return id.equals(ingredient.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
