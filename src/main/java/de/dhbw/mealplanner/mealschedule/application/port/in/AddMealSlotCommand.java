package de.dhbw.mealplanner.mealschedule.application.port.in;

import java.time.LocalTime;

public record AddMealSlotCommand(
        String name,
        LocalTime start,
        LocalTime end,
        int orderIndex
) {
}
