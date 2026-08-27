package de.dhbw.mealplanner.mealschedule.adapter.persistence.mapper;

import de.dhbw.mealplanner.mealschedule.adapter.persistence.entity.MealScheduleJpa;
import de.dhbw.mealplanner.mealschedule.adapter.persistence.entity.MealSlotJpa;
import de.dhbw.mealplanner.mealschedule.domain.model.MealSchedule;
import de.dhbw.mealplanner.mealschedule.domain.model.MealSlot;
import de.dhbw.mealplanner.mealschedule.domain.vo.MealSlotName;
import de.dhbw.mealplanner.mealschedule.domain.vo.TimeWindow;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public final class MealScheduleJpaMapper {

    public MealScheduleJpa toJpa(MealSchedule mealSchedule) {
        MealScheduleJpa mealScheduleJpa = new MealScheduleJpa(mealSchedule.id());
        mealSchedule.slots().stream()
                .map(this::toJpa)
                .forEach(mealScheduleJpa::addSlot);
        return mealScheduleJpa;
    }

    public MealSchedule toDomain(MealScheduleJpa mealScheduleJpa) {
        List<MealSlot> slots = mealScheduleJpa.getSlots().stream()
                .map(this::toDomain)
                .toList();
        return MealSchedule.rehydrate(mealScheduleJpa.getId(), slots);
    }

    private MealSlotJpa toJpa(MealSlot slot) {
        return new MealSlotJpa(
                slot.id(),
                slot.name().name(),
                slot.timeWindow().start(),
                slot.timeWindow().end(),
                slot.orderIndex()
        );
    }

    private MealSlot toDomain(MealSlotJpa slotJpa) {
        return MealSlot.rehydrate(
                slotJpa.getId(),
                new MealSlotName(slotJpa.getName()),
                new TimeWindow(slotJpa.getStartTime(), slotJpa.getEndTime()),
                slotJpa.getOrderIndex()
        );
    }
}
