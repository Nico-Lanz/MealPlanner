package de.dhbw.mealplanner.nutritionprogress.application.port.in;

import de.dhbw.mealplanner.nutritionprogress.domain.model.NutritionProgress;

import java.time.LocalDate;

public interface INutritionProgressUseCases {

    NutritionProgress getProgressForDate(LocalDate date);
}
