package de.dhbw.mealplanner.mealschedule.adapter.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalTime;

public record UpdateMealSlotRequest(
        @NotBlank @Size(max = 50) String name,
        @NotNull LocalTime start,
        @NotNull LocalTime end,
        @PositiveOrZero int orderIndex
) {
}
