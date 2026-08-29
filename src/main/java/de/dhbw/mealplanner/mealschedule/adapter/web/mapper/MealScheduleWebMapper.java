package de.dhbw.mealplanner.mealschedule.adapter.web.mapper;

import de.dhbw.mealplanner.mealschedule.adapter.web.dto.AddMealSlotRequest;
import de.dhbw.mealplanner.mealschedule.adapter.web.dto.MealScheduleResponse;
import de.dhbw.mealplanner.mealschedule.adapter.web.dto.MealSlotResponse;
import de.dhbw.mealplanner.mealschedule.adapter.web.dto.UpdateMealSlotRequest;
import de.dhbw.mealplanner.mealschedule.application.port.in.AddMealSlotCommand;
import de.dhbw.mealplanner.mealschedule.application.port.in.UpdateMealSlotCommand;
import de.dhbw.mealplanner.mealschedule.domain.model.MealSchedule;
import de.dhbw.mealplanner.mealschedule.domain.model.MealSlot;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public final class MealScheduleWebMapper {

    public AddMealSlotCommand toCommand(AddMealSlotRequest request) {
        return new AddMealSlotCommand(
                request.name(),
                request.start(),
                request.end()
        );
    }

    public UpdateMealSlotCommand toCommand(UUID slotId, UpdateMealSlotRequest request) {
        return new UpdateMealSlotCommand(
                slotId,
                request.name(),
                request.start(),
                request.end()
        );
    }

    public MealScheduleResponse toResponse(MealSchedule mealSchedule) {
        return new MealScheduleResponse(
                mealSchedule.id(),
                mealSchedule.slots().stream()
                        .map(this::toResponse)
                        .toList()
        );
    }

    public MealSlotResponse toResponse(MealSlot mealSlot) {
        return new MealSlotResponse(
                mealSlot.id(),
                mealSlot.name().name(),
                mealSlot.timeWindow().start(),
                mealSlot.timeWindow().end(),
                mealSlot.orderIndex()
        );
    }
}
