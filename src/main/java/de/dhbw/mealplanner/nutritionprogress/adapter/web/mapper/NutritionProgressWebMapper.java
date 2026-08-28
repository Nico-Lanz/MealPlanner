package de.dhbw.mealplanner.nutritionprogress.adapter.web.mapper;

import de.dhbw.mealplanner.nutritionprogress.adapter.web.dto.NutritionProgressResponse;
import de.dhbw.mealplanner.nutritionprogress.domain.model.NutritionProgress;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public final class NutritionProgressWebMapper {

    public NutritionProgressResponse toResponse(LocalDate date, NutritionProgress progress) {
        return new NutritionProgressResponse(
                date,
                progress.consumedCalories(),
                progress.consumedProtein(),
                progress.consumedCarbohydrates(),
                progress.consumedFat(),
                progress.targetCalories(),
                progress.targetProtein(),
                progress.targetCarbohydrates(),
                progress.targetFat(),
                progress.remainingCalories(),
                progress.remainingProtein(),
                progress.remainingCarbohydrates(),
                progress.remainingFat(),
                progress.caloriesProgressPercent(),
                progress.proteinProgressPercent(),
                progress.carbohydratesProgressPercent(),
                progress.fatProgressPercent()
        );
    }
}
