package de.dhbw.mealplanner.mealschedule.adapter.web.dto;

import java.time.LocalTime;
import java.util.UUID;

public record MealSlotResponse(
        UUID id,
        String name,
        LocalTime start,
        LocalTime end,
        int orderIndex
) {
}
