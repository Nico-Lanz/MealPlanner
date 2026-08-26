package de.dhbw.mealplanner.food.application.port.in;

import java.util.UUID;

public record SetFoodFavoriteCommand(UUID id, boolean favorite) {
}
