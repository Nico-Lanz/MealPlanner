package de.dhbw.mealplanner.mealschedule.application.port.out;

import de.dhbw.mealplanner.mealschedule.domain.model.MealSchedule;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IMealScheduleRepositoryPort {

    MealSchedule save(MealSchedule mealSchedule);

    Optional<MealSchedule> findById(UUID id);

    List<MealSchedule> findAll();

    Optional<MealSchedule> findCurrent();

    void deleteById(UUID id);
}
