package de.dhbw.mealplanner.nutritionday.application.port.in;

import java.util.UUID;

public record RemoveMealEntryCommand(UUID nutritionDayId, UUID mealEntryId) {
}
