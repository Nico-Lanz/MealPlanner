package de.dhbw.mealplanner.recipe.application.port.in;

import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.recipe.domain.model.Recipe;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface IRecipeUseCases {

    List<Recipe> getAllRecipes();

    Recipe getRecipeById(UUID id);

    Recipe createRecipe(CreateRecipeCommand command);

    Recipe renameRecipe(RenameRecipeCommand command);

    void deleteRecipe(UUID id);

    Recipe addIngredient(AddRecipeIngredientCommand command);

    Recipe removeIngredient(RemoveRecipeIngredientCommand command);

    AbsoluteNutritionValues calculateNutrition(UUID recipeId);

    BigDecimal calculateTotalWeight(UUID recipeId);
}
