package de.dhbw.mealplanner.nutritionday.application.port.in;

import de.dhbw.mealplanner.nutritionday.domain.model.NutritionDay;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface INutritionDayUseCases {

    NutritionDay getNutritionDayByDate(LocalDate date);

    List<NutritionDay> getAllNutritionDays();

    NutritionDay createNutritionDay(CreateNutritionDayCommand command);

    NutritionDay addMealEntry(AddMealEntryCommand command);

    NutritionDay removeMealEntry(RemoveMealEntryCommand command);

    void deleteNutritionDay(UUID id);
}
