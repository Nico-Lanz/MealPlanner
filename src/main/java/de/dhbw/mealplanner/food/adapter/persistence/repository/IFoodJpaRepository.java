package de.dhbw.mealplanner.food.adapter.persistence.repository;

import de.dhbw.mealplanner.food.adapter.persistence.entity.FoodJpa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IFoodJpaRepository extends JpaRepository<FoodJpa, UUID> {

    boolean existsByNameIgnoreCase(String name);
}
