package de.dhbw.mealplanner.food.domain.model;

import de.dhbw.mealplanner.food.domain.vo.FoodName;
import de.dhbw.mealplanner.food.domain.vo.NutritionValuesPer100g;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FoodTest {

    private static final NutritionValuesPer100g NUTRITION_VALUES = new NutritionValuesPer100g(
            new BigDecimal("104"), new BigDecimal("22"), BigDecimal.ZERO, new BigDecimal("1.5"));

    @Test
    void createNewGeneratesIdAndInitializesFood() {
        FoodName name = new FoodName("Cottage cheese");

        Food food = Food.createNew(name, NUTRITION_VALUES);

        assertAll(
                () -> assertNotNull(food.id()),
                () -> assertEquals(name, food.name()),
                () -> assertEquals(NUTRITION_VALUES, food.nutritionValuesPer100g()),
                () -> assertFalse(food.favorite())
        );
    }

    @Test
    void changesCreateNewInstancesAndLeaveOriginalUnchanged() {
        Food original = Food.createNew(new FoodName("Apple"), NUTRITION_VALUES);
        FoodName newName = new FoodName("Pear");
        NutritionValuesPer100g newValues = new NutritionValuesPer100g(
                new BigDecimal("57"), new BigDecimal("0.4"),
                new BigDecimal("15"), new BigDecimal("0.1"));

        Food favorite = original.withFavorite(true);
        Food renamed = original.withName(newName);
        Food changedNutrition = original.withNutritionValuesPer100g(newValues);

        assertAll(
                () -> assertNotSame(original, favorite),
                () -> assertNotSame(original, renamed),
                () -> assertNotSame(original, changedNutrition),
                () -> assertEquals(original.id(), favorite.id()),
                () -> assertEquals(original.id(), renamed.id()),
                () -> assertEquals(original.id(), changedNutrition.id()),
                () -> assertTrue(favorite.favorite()),
                () -> assertEquals(newName, renamed.name()),
                () -> assertEquals(newValues, changedNutrition.nutritionValuesPer100g()),
                () -> assertEquals(new FoodName("Apple"), original.name()),
                () -> assertEquals(NUTRITION_VALUES, original.nutritionValuesPer100g()),
                () -> assertFalse(original.favorite())
        );
    }

    @Test
    void rehydratedFoodsWithSameIdAreEqual() {
        UUID id = UUID.randomUUID();
        Food first = Food.rehydrate(id, new FoodName("Apple"), NUTRITION_VALUES, false);
        Food second = Food.rehydrate(id, new FoodName("Pear"), new NutritionValuesPer100g(
                new BigDecimal("57"), new BigDecimal("0.4"),
                new BigDecimal("15"), new BigDecimal("0.1")), true);

        assertAll(
                () -> assertEquals(id, first.id()),
                () -> assertEquals(new FoodName("Apple"), first.name()),
                () -> assertEquals(NUTRITION_VALUES, first.nutritionValuesPer100g()),
                () -> assertFalse(first.favorite()),
                () -> assertEquals(first, second),
                () -> assertEquals(first.hashCode(), second.hashCode())
        );
    }
}
