package de.dhbw.mealplanner.mealschedule.application.port.in;

import java.time.LocalTime;
import java.util.UUID;

public record UpdateMealSlotCommand(
        UUID mealSlotId,
        String name,
        LocalTime start,
        LocalTime end,
        int orderIndex
) {
}
