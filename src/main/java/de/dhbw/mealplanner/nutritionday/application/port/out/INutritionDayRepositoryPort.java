package de.dhbw.mealplanner.nutritionday.application.port.out;

import de.dhbw.mealplanner.nutritionday.domain.model.NutritionDay;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface INutritionDayRepositoryPort {

    NutritionDay save(NutritionDay nutritionDay);

    Optional<NutritionDay> findById(UUID id);

    Optional<NutritionDay> findByDate(LocalDate date);

    List<NutritionDay> findAll();

    void deleteById(UUID id);
}
