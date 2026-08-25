package de.dhbw.mealplanner.food.domain.vo;

import java.math.BigDecimal;

public record FoodAmount(BigDecimal grams) {

    public FoodAmount {
        if (grams == null) {
            throw new IllegalArgumentException("Food amount must not be null");
        }
        if (grams.signum() <= 0) {
            throw new IllegalArgumentException("Food amount must be greater than zero");
        }
    }
}
