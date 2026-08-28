package de.dhbw.mealplanner.nutritionprogress.domain.service;

import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.nutritionday.domain.model.NutritionDay;
import de.dhbw.mealplanner.nutritiongoal.domain.model.NutritionGoal;
import de.dhbw.mealplanner.nutritiongoal.domain.vo.NutritionTargets;
import de.dhbw.mealplanner.nutritionprogress.domain.model.NutritionProgress;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class NutritionProgressService {

    private static final BigDecimal ONE_HUNDRED = new BigDecimal("100");
    private static final BigDecimal ZERO_PERCENT = new BigDecimal("0.00");
    private static final BigDecimal FULL_PERCENT = new BigDecimal("100.00");
    private static final int PERCENT_SCALE = 2;

    public NutritionProgress calculate(NutritionDay nutritionDay, NutritionGoal nutritionGoal) {
        if (nutritionDay == null) {
            throw new IllegalArgumentException("Nutrition day must not be null");
        }
        if (nutritionGoal == null) {
            throw new IllegalArgumentException("Nutrition goal must not be null");
        }

        AbsoluteNutritionValues consumed = nutritionDay.calculateTotalNutrition();
        NutritionTargets target = nutritionGoal.targets();

        return new NutritionProgress(
                consumed.calories(),
                consumed.protein(),
                consumed.carbohydrates(),
                consumed.fat(),
                target.calories(),
                target.protein(),
                target.carbohydrates(),
                target.fat(),
                target.calories().subtract(consumed.calories()),
                target.protein().subtract(consumed.protein()),
                target.carbohydrates().subtract(consumed.carbohydrates()),
                target.fat().subtract(consumed.fat()),
                calculateProgressPercent(consumed.calories(), target.calories()),
                calculateProgressPercent(consumed.protein(), target.protein()),
                calculateProgressPercent(consumed.carbohydrates(), target.carbohydrates()),
                calculateProgressPercent(consumed.fat(), target.fat())
        );
    }

    private BigDecimal calculateProgressPercent(BigDecimal consumed, BigDecimal target) {
        if (target.signum() == 0) {
            return consumed.signum() == 0 ? ZERO_PERCENT : FULL_PERCENT;
        }

        return consumed
                .multiply(ONE_HUNDRED)
                .divide(target, PERCENT_SCALE, RoundingMode.HALF_UP);
    }
}
