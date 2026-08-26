package de.dhbw.mealplanner.nutritionday.application.port.in;

import java.time.LocalDate;

public record CreateNutritionDayCommand(LocalDate date) {
}
