package de.dhbw.mealplanner.recipe.application.service;

import de.dhbw.mealplanner.food.application.port.out.IFoodRepositoryPort;
import de.dhbw.mealplanner.food.application.service.FoodNotFoundException;
import de.dhbw.mealplanner.food.domain.model.Food;
import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.food.domain.vo.FoodAmount;
import de.dhbw.mealplanner.recipe.application.port.in.AddRecipeIngredientCommand;
import de.dhbw.mealplanner.recipe.application.port.in.CreateRecipeCommand;
import de.dhbw.mealplanner.recipe.application.port.in.IRecipeUseCases;
import de.dhbw.mealplanner.recipe.application.port.in.RemoveRecipeIngredientCommand;
import de.dhbw.mealplanner.recipe.application.port.in.RenameRecipeCommand;
import de.dhbw.mealplanner.recipe.application.port.out.IRecipeRepositoryPort;
import de.dhbw.mealplanner.recipe.domain.model.Recipe;
import de.dhbw.mealplanner.recipe.domain.model.RecipeIngredient;
import de.dhbw.mealplanner.recipe.domain.vo.RecipeName;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class RecipeService implements IRecipeUseCases {

    private static final AbsoluteNutritionValues ZERO_NUTRITION =
            new AbsoluteNutritionValues(
                    new BigDecimal("0.00"),
                    new BigDecimal("0.00"),
                    new BigDecimal("0.00"),
                    new BigDecimal("0.00")
            );

    private final IRecipeRepositoryPort recipeRepository;
    private final IFoodRepositoryPort foodRepository;

    public RecipeService(
            IRecipeRepositoryPort recipeRepository,
            IFoodRepositoryPort foodRepository
    ) {
        this.recipeRepository = Objects.requireNonNull(recipeRepository);
        this.foodRepository = Objects.requireNonNull(foodRepository);
    }

    @Override
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    @Override
    public Recipe getRecipeById(UUID id) {
        return findRecipe(id);
    }

    @Override
    public Recipe createRecipe(CreateRecipeCommand command) {
        Objects.requireNonNull(command);

        RecipeName name = new RecipeName(command.name());
        ensureNameAvailable(name);
        return recipeRepository.save(Recipe.createNew(name));
    }

    @Override
    public Recipe renameRecipe(RenameRecipeCommand command) {
        Objects.requireNonNull(command);

        Recipe recipe = findRecipe(command.recipeId());
        RecipeName name = new RecipeName(command.name());
        if (!recipe.name().equals(name)) {
            ensureNameAvailable(name);
        }

        return recipeRepository.save(recipe.withName(name));
    }

    @Override
    public void deleteRecipe(UUID id) {
        recipeRepository.deleteById(id);
    }

    @Override
    public Recipe addIngredient(AddRecipeIngredientCommand command) {
        Objects.requireNonNull(command);

        Recipe recipe = findRecipe(command.recipeId());
        findFood(command.foodId());
        FoodAmount amount = new FoodAmount(command.amountInGrams());
        RecipeIngredient ingredient = RecipeIngredient.createNew(command.foodId(), amount);

        return recipeRepository.save(recipe.addIngredient(ingredient));
    }

    @Override
    public Recipe removeIngredient(RemoveRecipeIngredientCommand command) {
        Objects.requireNonNull(command);

        Recipe recipe = findRecipe(command.recipeId());
        if (recipe.ingredients().stream()
                .noneMatch(ingredient -> ingredient.id().equals(command.ingredientId()))) {
            throw new RecipeIngredientNotFoundException(
                    command.recipeId(),
                    command.ingredientId()
            );
        }

        return recipeRepository.save(recipe.removeIngredient(command.ingredientId()));
    }

    @Override
    public AbsoluteNutritionValues calculateNutrition(UUID recipeId) {
        Recipe recipe = findRecipe(recipeId);

        return recipe.ingredients().stream()
                .map(ingredient -> nutritionFor(ingredient))
                .reduce(ZERO_NUTRITION, AbsoluteNutritionValues::add);
    }

    @Override
    public BigDecimal calculateTotalWeight(UUID recipeId) {
        Recipe recipe = findRecipe(recipeId);

        return recipe.ingredients().stream()
                .map(ingredient -> ingredient.amount().grams())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private Recipe findRecipe(UUID id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new RecipeNotFoundException(id));
    }

    private Food findFood(UUID id) {
        return foodRepository.findById(id)
                .orElseThrow(() -> new FoodNotFoundException(id));
    }

    private AbsoluteNutritionValues nutritionFor(RecipeIngredient ingredient) {
        Food food = findFood(ingredient.foodId());
        return food.nutritionValuesPer100g().scaleTo(ingredient.amount());
    }

    private void ensureNameAvailable(RecipeName name) {
        if (recipeRepository.existsByName(name)) {
            throw new RecipeAlreadyExistsException(name);
        }
    }
}
