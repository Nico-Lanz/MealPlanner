package de.dhbw.mealplanner.food.adapter.web.dto;

import jakarta.validation.constraints.NotNull;

public record SetFoodFavoriteRequest(@NotNull Boolean favorite) {
}
