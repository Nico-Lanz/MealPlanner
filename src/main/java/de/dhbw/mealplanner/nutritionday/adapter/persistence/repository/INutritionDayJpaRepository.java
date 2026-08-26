package de.dhbw.mealplanner.nutritionday.adapter.persistence.repository;

import de.dhbw.mealplanner.nutritionday.adapter.persistence.entity.NutritionDayJpa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public interface INutritionDayJpaRepository extends JpaRepository<NutritionDayJpa, UUID> {

    Optional<NutritionDayJpa> findByDate(LocalDate date);
}
