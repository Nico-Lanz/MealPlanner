package de.dhbw.mealplanner.nutritiongoal.adapter.persistence.repository;

import de.dhbw.mealplanner.nutritiongoal.adapter.persistence.entity.NutritionGoalJpa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface INutritionGoalJpaRepository extends JpaRepository<NutritionGoalJpa, UUID> {

    Optional<NutritionGoalJpa> findFirstByOrderByIdAsc();
}
