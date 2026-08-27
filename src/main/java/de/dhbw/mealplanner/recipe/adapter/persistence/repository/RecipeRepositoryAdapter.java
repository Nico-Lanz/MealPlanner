package de.dhbw.mealplanner.recipe.adapter.persistence.repository;

import de.dhbw.mealplanner.recipe.adapter.persistence.entity.RecipeJpa;
import de.dhbw.mealplanner.recipe.adapter.persistence.mapper.RecipeJpaMapper;
import de.dhbw.mealplanner.recipe.application.port.out.IRecipeRepositoryPort;
import de.dhbw.mealplanner.recipe.domain.model.Recipe;
import de.dhbw.mealplanner.recipe.domain.vo.RecipeName;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class RecipeRepositoryAdapter implements IRecipeRepositoryPort {

    private final IRecipeJpaRepository recipeJpaRepository;
    private final RecipeJpaMapper mapper;

    public RecipeRepositoryAdapter(
            IRecipeJpaRepository recipeJpaRepository,
            RecipeJpaMapper mapper
    ) {
        this.recipeJpaRepository = recipeJpaRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public Recipe save(Recipe recipe) {
        RecipeJpa savedRecipe = recipeJpaRepository.save(mapper.toJpa(recipe));
        return mapper.toDomain(savedRecipe);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Recipe> findById(UUID id) {
        return recipeJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Recipe> findAll() {
        return recipeJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        recipeJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByName(RecipeName name) {
        return recipeJpaRepository.existsByNameIgnoreCase(name.name());
    }
}
