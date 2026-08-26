package de.dhbw.mealplanner.food.domain.vo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FoodNameTest {

    @Test
    void acceptsAndNormalizesValidName() {
        FoodName foodName = new FoodName("  Apple  ");

        assertAll(
                () -> assertEquals("Apple", foodName.name()),
                () -> assertEquals(new FoodName("Apple"), foodName)
        );
    }

    @Test
    void rejectsInvalidNames() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new FoodName(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> new FoodName("")),
                () -> assertThrows(IllegalArgumentException.class, () -> new FoodName("   ")),
                () -> assertThrows(IllegalArgumentException.class, () -> new FoodName("a".repeat(101)))
        );
    }
}
