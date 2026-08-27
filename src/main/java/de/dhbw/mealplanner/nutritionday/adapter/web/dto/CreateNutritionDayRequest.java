package de.dhbw.mealplanner.nutritionday.adapter.web.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateNutritionDayRequest(@NotNull LocalDate date) {
}
