package de.dhbw.mealplanner.mealschedule.adapter.persistence.repository;

import de.dhbw.mealplanner.mealschedule.adapter.persistence.entity.MealScheduleJpa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface IMealScheduleJpaRepository extends JpaRepository<MealScheduleJpa, UUID> {

    Optional<MealScheduleJpa> findFirstByOrderByIdAsc();
}
