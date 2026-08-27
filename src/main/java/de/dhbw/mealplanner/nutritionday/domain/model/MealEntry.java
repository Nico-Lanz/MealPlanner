package de.dhbw.mealplanner.nutritionday.domain.model;

import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.food.domain.vo.FoodAmount;

import java.util.UUID;

public final class MealEntry {

    private final UUID id;
    private final UUID sourceId;
    private final MealEntrySourceType sourceType;
    private final String name;
    private final FoodAmount amount;
    private final AbsoluteNutritionValues nutritionSnapshot;
    private final UUID mealSlotId;

    private MealEntry(
            UUID id,
            UUID sourceId,
            MealEntrySourceType sourceType,
            String name,
            FoodAmount amount,
            AbsoluteNutritionValues nutritionSnapshot,
            UUID mealSlotId
    ) {
        if (id == null) {
            throw new IllegalArgumentException("Meal entry id must not be null");
        }
        if (sourceId == null) {
            throw new IllegalArgumentException("Meal entry source id must not be null");
        }
        if (sourceType == null) {
            throw new IllegalArgumentException("Meal entry source type must not be null");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Meal entry name must not be empty");
        }
        if (amount == null) {
            throw new IllegalArgumentException("Meal entry amount must not be null");
        }
        if (nutritionSnapshot == null) {
            throw new IllegalArgumentException("Nutrition snapshot must not be null");
        }

        this.id = id;
        this.sourceId = sourceId;
        this.sourceType = sourceType;
        this.name = name.trim();
        this.amount = amount;
        this.nutritionSnapshot = nutritionSnapshot;
        this.mealSlotId = mealSlotId;
    }

    public static MealEntry createNew(
            UUID sourceId,
            MealEntrySourceType sourceType,
            String name,
            FoodAmount amount,
            AbsoluteNutritionValues nutritionSnapshot,
            UUID mealSlotId
    ) {
        return new MealEntry(
                UUID.randomUUID(),
                sourceId,
                sourceType,
                name,
                amount,
                nutritionSnapshot,
                mealSlotId
        );
    }

    public static MealEntry rehydrate(
            UUID id,
            UUID sourceId,
            MealEntrySourceType sourceType,
            String name,
            FoodAmount amount,
            AbsoluteNutritionValues nutritionSnapshot,
            UUID mealSlotId
    ) {
        return new MealEntry(id, sourceId, sourceType, name, amount, nutritionSnapshot, mealSlotId);
    }

    public UUID id() {
        return id;
    }

    public UUID sourceId() {
        return sourceId;
    }

    public MealEntrySourceType sourceType() {
        return sourceType;
    }

    public String name() {
        return name;
    }

    public FoodAmount amount() {
        return amount;
    }

    public AbsoluteNutritionValues nutritionSnapshot() {
        return nutritionSnapshot;
    }

    public UUID mealSlotId() {
        return mealSlotId;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof MealEntry mealEntry)) {
            return false;
        }
        return id.equals(mealEntry.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
