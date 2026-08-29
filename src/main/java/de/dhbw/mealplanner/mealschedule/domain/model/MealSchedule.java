package de.dhbw.mealplanner.mealschedule.domain.model;

import de.dhbw.mealplanner.mealschedule.domain.vo.MealSlotName;
import de.dhbw.mealplanner.mealschedule.domain.vo.TimeWindow;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public final class MealSchedule {

    private final UUID id;
    private final List<MealSlot> slots;

    private MealSchedule(UUID id, List<MealSlot> slots) {
        if (id == null) {
            throw new IllegalArgumentException("Meal schedule id must not be null");
        }
        if (slots == null) {
            throw new IllegalArgumentException("Meal schedule slots must not be null");
        }

        validateSlots(slots);

        this.id = id;
        this.slots = normalizeSlots(slots);
    }

    public static MealSchedule createDefault() {
        return new MealSchedule(
                UUID.randomUUID(),
                List.of(
                        createSlot("Breakfast", 0, 0, 9),
                        createSlot("Snack 1", 9, 0, 11),
                        createSlot("Lunch", 11, 0, 13),
                        createSlot("Snack 2", 13, 0, 16),
                        createSlot("Dinner", 16, 0, 20),
                        createSlot("Snack 3", 20, 0, 0)
                )
        );
    }

    public static MealSchedule rehydrate(UUID id, List<MealSlot> slots) {
        return new MealSchedule(id, slots);
    }

    public MealSchedule addSlot(MealSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Meal slot must not be null");
        }

        List<MealSlot> updatedSlots = new ArrayList<>(slots);
        updatedSlots.add(slot);
        return new MealSchedule(id, updatedSlots);
    }

    public MealSchedule removeSlot(UUID slotId) {
        if (slotId == null) {
            throw new IllegalArgumentException("Meal slot id must not be null");
        }
        if (slots.stream().noneMatch(slot -> slot.id().equals(slotId))) {
            throw new IllegalArgumentException("Meal slot not found: " + slotId);
        }

        List<MealSlot> updatedSlots = slots.stream()
                .filter(slot -> !slot.id().equals(slotId))
                .toList();
        return new MealSchedule(id, updatedSlots);
    }

    public MealSchedule updateSlot(MealSlot updatedSlot) {
        if (updatedSlot == null) {
            throw new IllegalArgumentException("Meal slot must not be null");
        }
        if (slots.stream().noneMatch(slot -> slot.id().equals(updatedSlot.id()))) {
            throw new IllegalArgumentException("Meal slot not found: " + updatedSlot.id());
        }

        List<MealSlot> updatedSlots = slots.stream()
                .map(slot -> slot.id().equals(updatedSlot.id()) ? updatedSlot : slot)
                .toList();
        return new MealSchedule(id, updatedSlots);
    }

    public Optional<MealSlot> findSlotForTime(LocalTime time) {
        if (time == null) {
            throw new IllegalArgumentException("Time must not be null");
        }
        return slots.stream()
                .filter(slot -> slot.timeWindow().contains(time))
                .findFirst();
    }

    public UUID id() {
        return id;
    }

    public List<MealSlot> slots() {
        return slots;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof MealSchedule schedule)) {
            return false;
        }
        return id.equals(schedule.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    private static MealSlot createSlot(
            String name,
            int startHour,
            int startMinute,
            int endHour
    ) {
        return MealSlot.createNew(
                new MealSlotName(name),
                new TimeWindow(
                        LocalTime.of(startHour, startMinute),
                        LocalTime.of(endHour, 0)
                )
        );
    }

    private static void validateSlots(List<MealSlot> slots) {
        HashSet<UUID> ids = new HashSet<>();

        for (int index = 0; index < slots.size(); index++) {
            MealSlot slot = slots.get(index);
            if (slot == null) {
                throw new IllegalArgumentException("Meal schedule slots must not contain null");
            }
            if (!ids.add(slot.id())) {
                throw new IllegalArgumentException("Meal slot id already exists: " + slot.id());
            }

            for (int otherIndex = 0; otherIndex < index; otherIndex++) {
                MealSlot other = slots.get(otherIndex);
                if (overlaps(slot.timeWindow(), other.timeWindow())) {
                    throw new IllegalArgumentException("Meal slot time windows must not overlap");
                }
            }
        }
    }

    private static List<MealSlot> normalizeSlots(List<MealSlot> slots) {
        List<MealSlot> sortedSlots = slots.stream()
                .sorted(Comparator.comparing(slot -> slot.timeWindow().start()))
                .toList();
        List<MealSlot> normalizedSlots = new ArrayList<>(sortedSlots.size());

        for (int index = 0; index < sortedSlots.size(); index++) {
            normalizedSlots.add(sortedSlots.get(index).withOrderIndex(index));
        }

        return List.copyOf(normalizedSlots);
    }

    private static boolean overlaps(TimeWindow first, TimeWindow second) {
        return first.contains(second.start()) || second.contains(first.start());
    }
}
