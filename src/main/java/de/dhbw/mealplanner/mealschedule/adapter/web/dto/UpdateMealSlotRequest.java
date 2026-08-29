package de.dhbw.mealplanner.mealschedule.adapter.web.dto;

import jakarta.validation.constraints.Size;

import java.time.LocalTime;

public record UpdateMealSlotRequest(
        @Size(max = 50) String name,
        LocalTime start,
        LocalTime end
) {
}
