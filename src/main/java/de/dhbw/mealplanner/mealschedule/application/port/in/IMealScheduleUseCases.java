package de.dhbw.mealplanner.mealschedule.application.port.in;

import de.dhbw.mealplanner.mealschedule.domain.model.MealSchedule;
import de.dhbw.mealplanner.mealschedule.domain.model.MealSlot;

import java.time.LocalTime;
import java.util.Optional;

public interface IMealScheduleUseCases {

    MealSchedule getCurrentMealSchedule();

    MealSchedule createDefaultMealSchedule();

    MealSchedule addMealSlot(AddMealSlotCommand command);

    MealSchedule updateMealSlot(UpdateMealSlotCommand command);

    MealSchedule removeMealSlot(RemoveMealSlotCommand command);

    Optional<MealSlot> findMealSlotForTime(LocalTime time);
}
