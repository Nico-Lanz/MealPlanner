package de.dhbw.mealplanner.mealschedule.domain.model;

import de.dhbw.mealplanner.mealschedule.domain.vo.MealSlotName;
import de.dhbw.mealplanner.mealschedule.domain.vo.TimeWindow;

import java.util.UUID;

public final class MealSlot {

    private final UUID id;
    private final MealSlotName name;
    private final TimeWindow timeWindow;
    private final int orderIndex;

    private MealSlot(
            UUID id,
            MealSlotName name,
            TimeWindow timeWindow,
            int orderIndex
    ) {
        if (id == null) {
            throw new IllegalArgumentException("Meal slot id must not be null");
        }
        if (name == null) {
            throw new IllegalArgumentException("Meal slot name must not be null");
        }
        if (timeWindow == null) {
            throw new IllegalArgumentException("Meal slot time window must not be null");
        }
        if (orderIndex < 0) {
            throw new IllegalArgumentException("Meal slot order index must not be negative");
        }

        this.id = id;
        this.name = name;
        this.timeWindow = timeWindow;
        this.orderIndex = orderIndex;
    }

    public static MealSlot createNew(
            MealSlotName name,
            TimeWindow timeWindow,
            int orderIndex
    ) {
        return new MealSlot(UUID.randomUUID(), name, timeWindow, orderIndex);
    }

    public static MealSlot rehydrate(
            UUID id,
            MealSlotName name,
            TimeWindow timeWindow,
            int orderIndex
    ) {
        return new MealSlot(id, name, timeWindow, orderIndex);
    }

    public MealSlot rename(MealSlotName name) {
        return new MealSlot(id, name, timeWindow, orderIndex);
    }

    public MealSlot changeTimeWindow(TimeWindow timeWindow) {
        return new MealSlot(id, name, timeWindow, orderIndex);
    }

    public MealSlot withOrderIndex(int orderIndex) {
        return new MealSlot(id, name, timeWindow, orderIndex);
    }

    public UUID id() {
        return id;
    }

    public MealSlotName name() {
        return name;
    }

    public TimeWindow timeWindow() {
        return timeWindow;
    }

    public int orderIndex() {
        return orderIndex;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof MealSlot mealSlot)) {
            return false;
        }
        return id.equals(mealSlot.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
