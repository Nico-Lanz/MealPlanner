package de.dhbw.mealplanner.food.domain.vo;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AbsoluteNutritionValuesTest {

    @Test
    void addsAllValuesWithoutChangingOriginals() {
        AbsoluteNutritionValues first = new AbsoluteNutritionValues(
                new BigDecimal("100.00"), new BigDecimal("10.00"),
                new BigDecimal("20.00"), new BigDecimal("5.00"));
        AbsoluteNutritionValues second = new AbsoluteNutritionValues(
                new BigDecimal("50.00"), new BigDecimal("5.00"),
                new BigDecimal("10.00"), new BigDecimal("2.50"));

        AbsoluteNutritionValues result = first.add(second);

        assertAll(
                () -> assertEquals(new AbsoluteNutritionValues(
                        new BigDecimal("150.00"), new BigDecimal("15.00"),
                        new BigDecimal("30.00"), new BigDecimal("7.50")), result),
                () -> assertEquals(new AbsoluteNutritionValues(
                        new BigDecimal("100.00"), new BigDecimal("10.00"),
                        new BigDecimal("20.00"), new BigDecimal("5.00")), first),
                () -> assertEquals(new AbsoluteNutritionValues(
                        new BigDecimal("50.00"), new BigDecimal("5.00"),
                        new BigDecimal("10.00"), new BigDecimal("2.50")), second)
        );
    }
}
