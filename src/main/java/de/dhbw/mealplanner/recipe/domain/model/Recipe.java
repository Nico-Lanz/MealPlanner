package de.dhbw.mealplanner.recipe.domain.model;

import de.dhbw.mealplanner.recipe.domain.vo.RecipeName;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

public final class Recipe {

    private final UUID id;
    private final RecipeName name;
    private final List<RecipeIngredient> ingredients;

    private Recipe(UUID id, RecipeName name, List<RecipeIngredient> ingredients) {
        if (id == null) {
            throw new IllegalArgumentException("Recipe id must not be null");
        }
        if (name == null) {
            throw new IllegalArgumentException("Recipe name must not be null");
        }
        if (ingredients == null) {
            throw new IllegalArgumentException("Recipe ingredients must not be null");
        }

        ensureUniqueIngredientIds(ingredients);

        this.id = id;
        this.name = name;
        this.ingredients = List.copyOf(ingredients);
    }

    public static Recipe createNew(RecipeName name) {
        return new Recipe(UUID.randomUUID(), name, List.of());
    }

    public static Recipe rehydrate(
            UUID id,
            RecipeName name,
            List<RecipeIngredient> ingredients
    ) {
        return new Recipe(id, name, ingredients);
    }

    public Recipe withName(RecipeName name) {
        return new Recipe(id, name, ingredients);
    }

    public Recipe addIngredient(RecipeIngredient ingredient) {
        if (ingredient == null) {
            throw new IllegalArgumentException("Recipe ingredient must not be null");
        }
        if (ingredients.stream().anyMatch(existing -> existing.id().equals(ingredient.id()))) {
            throw new IllegalArgumentException(
                    "Recipe ingredient id already exists: " + ingredient.id()
            );
        }

        List<RecipeIngredient> updatedIngredients = new ArrayList<>(ingredients);
        updatedIngredients.add(ingredient);
        return new Recipe(id, name, updatedIngredients);
    }

    public Recipe removeIngredient(UUID ingredientId) {
        if (ingredientId == null) {
            throw new IllegalArgumentException("Recipe ingredient id must not be null");
        }
        if (ingredients.stream().noneMatch(ingredient -> ingredient.id().equals(ingredientId))) {
            throw new IllegalArgumentException("Recipe ingredient not found: " + ingredientId);
        }

        List<RecipeIngredient> updatedIngredients = ingredients.stream()
                .filter(ingredient -> !ingredient.id().equals(ingredientId))
                .toList();
        return new Recipe(id, name, updatedIngredients);
    }

    public UUID id() {
        return id;
    }

    public RecipeName name() {
        return name;
    }

    public List<RecipeIngredient> ingredients() {
        return ingredients;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Recipe recipe)) {
            return false;
        }
        return id.equals(recipe.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    private static void ensureUniqueIngredientIds(List<RecipeIngredient> ingredients) {
        HashSet<UUID> ingredientIds = new HashSet<>();
        for (RecipeIngredient ingredient : ingredients) {
            if (ingredient == null) {
                throw new IllegalArgumentException("Recipe ingredients must not contain null");
            }
            if (!ingredientIds.add(ingredient.id())) {
                throw new IllegalArgumentException(
                        "Recipe ingredient id already exists: " + ingredient.id()
                );
            }
        }
    }
}
