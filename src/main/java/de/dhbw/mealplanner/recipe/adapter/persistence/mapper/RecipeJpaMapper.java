package de.dhbw.mealplanner.recipe.adapter.persistence.mapper;

import de.dhbw.mealplanner.food.domain.vo.FoodAmount;
import de.dhbw.mealplanner.recipe.adapter.persistence.entity.RecipeIngredientJpa;
import de.dhbw.mealplanner.recipe.adapter.persistence.entity.RecipeJpa;
import de.dhbw.mealplanner.recipe.domain.model.Recipe;
import de.dhbw.mealplanner.recipe.domain.model.RecipeIngredient;
import de.dhbw.mealplanner.recipe.domain.vo.RecipeName;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public final class RecipeJpaMapper {

    public RecipeJpa toJpa(Recipe recipe) {
        RecipeJpa recipeJpa = new RecipeJpa(recipe.id(), recipe.name().name());
        recipe.ingredients().stream()
                .map(this::toJpa)
                .forEach(recipeJpa::addIngredient);
        return recipeJpa;
    }

    public Recipe toDomain(RecipeJpa recipeJpa) {
        List<RecipeIngredient> ingredients = recipeJpa.getIngredients().stream()
                .map(this::toDomain)
                .toList();
        return Recipe.rehydrate(
                recipeJpa.getId(),
                new RecipeName(recipeJpa.getName()),
                ingredients
        );
    }

    private RecipeIngredientJpa toJpa(RecipeIngredient ingredient) {
        return new RecipeIngredientJpa(
                ingredient.id(),
                ingredient.foodId(),
                ingredient.amount().grams()
        );
    }

    private RecipeIngredient toDomain(RecipeIngredientJpa ingredientJpa) {
        return RecipeIngredient.rehydrate(
                ingredientJpa.getId(),
                ingredientJpa.getFoodId(),
                new FoodAmount(ingredientJpa.getAmountInGrams())
        );
    }
}
