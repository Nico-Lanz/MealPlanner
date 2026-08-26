package de.dhbw.mealplanner.food.domain.vo;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NutritionValuesPer100gTest {

    @Test
    void rejectsNullAndNegativeNutritionValues() {
        BigDecimal negative = new BigDecimal("-1");

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new NutritionValuesPer100g(
                        negative, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> new NutritionValuesPer100g(
                        BigDecimal.ZERO, negative, BigDecimal.ZERO, BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> new NutritionValuesPer100g(
                        BigDecimal.ZERO, BigDecimal.ZERO, negative, BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> new NutritionValuesPer100g(
                        BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, negative)),
                () -> assertThrows(IllegalArgumentException.class, () -> new NutritionValuesPer100g(
                        null, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> new NutritionValuesPer100g(
                        BigDecimal.ZERO, null, BigDecimal.ZERO, BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> new NutritionValuesPer100g(
                        BigDecimal.ZERO, BigDecimal.ZERO, null, BigDecimal.ZERO)),
                () -> assertThrows(IllegalArgumentException.class, () -> new NutritionValuesPer100g(
                        BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, null))
        );
    }

    @Test
    void scalesNutritionValuesAndRoundsToTwoDecimalPlaces() {
        NutritionValuesPer100g values = new NutritionValuesPer100g(
                new BigDecimal("104"), new BigDecimal("22"),
                BigDecimal.ZERO, new BigDecimal("1.5"));

        AbsoluteNutritionValues result = values.scaleTo(new FoodAmount(new BigDecimal("250")));

        assertEquals(new AbsoluteNutritionValues(
                new BigDecimal("260.00"), new BigDecimal("55.00"),
                new BigDecimal("0.00"), new BigDecimal("3.75")), result);
    }
}
