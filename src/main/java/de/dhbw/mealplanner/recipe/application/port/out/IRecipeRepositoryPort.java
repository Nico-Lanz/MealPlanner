package de.dhbw.mealplanner.recipe.application.port.out;

import de.dhbw.mealplanner.recipe.domain.model.Recipe;
import de.dhbw.mealplanner.recipe.domain.vo.RecipeName;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IRecipeRepositoryPort {

    Recipe save(Recipe recipe);

    Optional<Recipe> findById(UUID id);

    List<Recipe> findAll();

    void deleteById(UUID id);

    boolean existsByName(RecipeName name);
}
