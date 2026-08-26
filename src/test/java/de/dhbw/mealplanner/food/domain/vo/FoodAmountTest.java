package de.dhbw.mealplanner.food.domain.vo;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FoodAmountTest {

    @Test
    void acceptsPositiveAmountWithValueEquality() {
        FoodAmount amount = new FoodAmount(new BigDecimal("250"));

        assertAll(
                () -> assertEquals(new BigDecimal("250"), amount.grams()),
                () -> assertEquals(new FoodAmount(new BigDecimal("250")), amount)
        );
    }

    @Test
    void rejectsNullZeroAndNegativeAmounts() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new FoodAmount(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> new FoodAmount(BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new FoodAmount(new BigDecimal("-0.01")))
        );
    }
}
