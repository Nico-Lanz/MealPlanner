package de.dhbw.mealplanner.food.domain.model;

import de.dhbw.mealplanner.food.domain.vo.FoodName;
import de.dhbw.mealplanner.food.domain.vo.NutritionValuesPer100g;

import java.util.UUID;

public final class Food {

    private final UUID id;
    private final FoodName name;
    private final NutritionValuesPer100g nutritionValuesPer100g;
    private final boolean favorite;

    private Food(
            UUID id,
            FoodName name,
            NutritionValuesPer100g nutritionValuesPer100g,
            boolean favorite
    ) {
        if (id == null) {
            throw new IllegalArgumentException("Food id must not be null");
        }
        if (name == null) {
            throw new IllegalArgumentException("Food name must not be null");
        }
        if (nutritionValuesPer100g == null) {
            throw new IllegalArgumentException("Nutrition values must not be null");
        }

        this.id = id;
        this.name = name;
        this.nutritionValuesPer100g = nutritionValuesPer100g;
        this.favorite = favorite;
    }

    public static Food createNew(FoodName name, NutritionValuesPer100g nutritionValuesPer100g) {
        return new Food(UUID.randomUUID(), name, nutritionValuesPer100g, false);
    }

    public static Food rehydrate(
            UUID id,
            FoodName name,
            NutritionValuesPer100g nutritionValuesPer100g,
            boolean favorite
    ) {
        return new Food(id, name, nutritionValuesPer100g, favorite);
    }

    public Food withFavorite(boolean favorite) {
        return new Food(id, name, nutritionValuesPer100g, favorite);
    }

    public Food withName(FoodName name) {
        return new Food(id, name, nutritionValuesPer100g, favorite);
    }

    public Food withNutritionValuesPer100g(NutritionValuesPer100g nutritionValuesPer100g) {
        return new Food(id, name, nutritionValuesPer100g, favorite);
    }

    public UUID id() {
        return id;
    }

    public FoodName name() {
        return name;
    }

    public NutritionValuesPer100g nutritionValuesPer100g() {
        return nutritionValuesPer100g;
    }

    public boolean favorite() {
        return favorite;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Food food)) {
            return false;
        }
        return id.equals(food.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
