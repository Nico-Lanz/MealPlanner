package de.dhbw.mealplanner.mealschedule.adapter.web.dto;

import java.util.List;
import java.util.UUID;

public record MealScheduleResponse(
        UUID id,
        List<MealSlotResponse> slots
) {
}
