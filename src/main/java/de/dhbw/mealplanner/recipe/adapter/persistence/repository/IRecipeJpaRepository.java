package de.dhbw.mealplanner.recipe.adapter.persistence.repository;

import de.dhbw.mealplanner.recipe.adapter.persistence.entity.RecipeJpa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IRecipeJpaRepository extends JpaRepository<RecipeJpa, UUID> {

    boolean existsByNameIgnoreCase(String name);
}
