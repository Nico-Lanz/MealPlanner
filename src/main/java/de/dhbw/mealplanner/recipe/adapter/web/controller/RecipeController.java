package de.dhbw.mealplanner.recipe.adapter.web.controller;

import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.recipe.adapter.web.dto.AddRecipeIngredientRequest;
import de.dhbw.mealplanner.recipe.adapter.web.dto.CreateRecipeRequest;
import de.dhbw.mealplanner.recipe.adapter.web.dto.RecipeResponse;
import de.dhbw.mealplanner.recipe.adapter.web.dto.RenameRecipeRequest;
import de.dhbw.mealplanner.recipe.adapter.web.mapper.RecipeWebMapper;
import de.dhbw.mealplanner.recipe.application.port.in.IRecipeUseCases;
import de.dhbw.mealplanner.recipe.application.port.in.RemoveRecipeIngredientCommand;
import de.dhbw.mealplanner.recipe.domain.model.Recipe;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/recipes")
public final class RecipeController {

    private final IRecipeUseCases recipeUseCases;
    private final RecipeWebMapper mapper;

    public RecipeController(IRecipeUseCases recipeUseCases, RecipeWebMapper mapper) {
        this.recipeUseCases = recipeUseCases;
        this.mapper = mapper;
    }

    @GetMapping
    public List<RecipeResponse> getAllRecipes() {
        return recipeUseCases.getAllRecipes().stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public RecipeResponse getRecipeById(@PathVariable UUID id) {
        return toResponse(recipeUseCases.getRecipeById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecipeResponse createRecipe(@Valid @RequestBody CreateRecipeRequest request) {
        return toResponse(recipeUseCases.createRecipe(mapper.toCommand(request)));
    }

    @PatchMapping("/{id}/name")
    public RecipeResponse renameRecipe(
            @PathVariable UUID id,
            @Valid @RequestBody RenameRecipeRequest request
    ) {
        return toResponse(recipeUseCases.renameRecipe(mapper.toCommand(id, request)));
    }

    @PostMapping("/{id}/ingredients")
    @ResponseStatus(HttpStatus.CREATED)
    public RecipeResponse addIngredient(
            @PathVariable UUID id,
            @Valid @RequestBody AddRecipeIngredientRequest request
    ) {
        return toResponse(recipeUseCases.addIngredient(mapper.toCommand(id, request)));
    }

    @DeleteMapping("/{id}/ingredients/{ingredientId}")
    public RecipeResponse removeIngredient(
            @PathVariable UUID id,
            @PathVariable UUID ingredientId
    ) {
        return toResponse(
                recipeUseCases.removeIngredient(
                        new RemoveRecipeIngredientCommand(id, ingredientId)
                )
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRecipe(@PathVariable UUID id) {
        recipeUseCases.deleteRecipe(id);
    }

    private RecipeResponse toResponse(Recipe recipe) {
        BigDecimal totalWeight = recipeUseCases.calculateTotalWeight(recipe.id());
        AbsoluteNutritionValues totalNutrition = recipeUseCases.calculateNutrition(recipe.id());
        return mapper.toResponse(recipe, totalWeight, totalNutrition);
    }
}
