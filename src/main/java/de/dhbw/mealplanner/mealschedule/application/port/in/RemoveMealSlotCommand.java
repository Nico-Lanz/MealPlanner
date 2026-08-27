package de.dhbw.mealplanner.mealschedule.application.port.in;

import java.util.UUID;

public record RemoveMealSlotCommand(UUID mealSlotId) {
}
