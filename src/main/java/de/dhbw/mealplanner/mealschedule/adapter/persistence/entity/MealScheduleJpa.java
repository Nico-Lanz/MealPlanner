package de.dhbw.mealplanner.mealschedule.adapter.persistence.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "meal_schedules")
public class MealScheduleJpa {

    @Id
    private UUID id;

    @OneToMany(mappedBy = "mealSchedule", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MealSlotJpa> slots = new ArrayList<>();

    protected MealScheduleJpa() {
    }

    public MealScheduleJpa(UUID id) {
        this.id = id;
    }

    public void addSlot(MealSlotJpa slot) {
        slots.add(slot);
        slot.attachTo(this);
    }

    public UUID getId() {
        return id;
    }

    public List<MealSlotJpa> getSlots() {
        return slots;
    }
}
