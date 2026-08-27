package de.dhbw.mealplanner.recipe.adapter.web.mapper;

import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.recipe.adapter.web.dto.AddRecipeIngredientRequest;
import de.dhbw.mealplanner.recipe.adapter.web.dto.CreateRecipeRequest;
import de.dhbw.mealplanner.recipe.adapter.web.dto.RecipeIngredientResponse;
import de.dhbw.mealplanner.recipe.adapter.web.dto.RecipeResponse;
import de.dhbw.mealplanner.recipe.adapter.web.dto.RenameRecipeRequest;
import de.dhbw.mealplanner.recipe.application.port.in.AddRecipeIngredientCommand;
import de.dhbw.mealplanner.recipe.application.port.in.CreateRecipeCommand;
import de.dhbw.mealplanner.recipe.application.port.in.RenameRecipeCommand;
import de.dhbw.mealplanner.recipe.domain.model.Recipe;
import de.dhbw.mealplanner.recipe.domain.model.RecipeIngredient;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
public final class RecipeWebMapper {

    public CreateRecipeCommand toCommand(CreateRecipeRequest request) {
        return new CreateRecipeCommand(request.name());
    }

    public RenameRecipeCommand toCommand(UUID recipeId, RenameRecipeRequest request) {
        return new RenameRecipeCommand(recipeId, request.name());
    }

    public AddRecipeIngredientCommand toCommand(
            UUID recipeId,
            AddRecipeIngredientRequest request
    ) {
        return new AddRecipeIngredientCommand(
                recipeId,
                request.foodId(),
                request.amountInGrams()
        );
    }

    public RecipeResponse toResponse(
            Recipe recipe,
            BigDecimal totalWeight,
            AbsoluteNutritionValues totalNutrition
    ) {
        return new RecipeResponse(
                recipe.id(),
                recipe.name().name(),
                recipe.ingredients().stream().map(this::toResponse).toList(),
                totalWeight,
                totalNutrition.calories(),
                totalNutrition.protein(),
                totalNutrition.carbohydrates(),
                totalNutrition.fat()
        );
    }

    public RecipeIngredientResponse toResponse(RecipeIngredient ingredient) {
        return new RecipeIngredientResponse(
                ingredient.id(),
                ingredient.foodId(),
                ingredient.amount().grams()
        );
    }
}
