package de.dhbw.mealplanner.recipe.adapter.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateRecipeRequest(
        @NotBlank @Size(max = 100) String name
) {
}
