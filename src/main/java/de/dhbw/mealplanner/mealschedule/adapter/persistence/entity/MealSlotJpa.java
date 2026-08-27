package de.dhbw.mealplanner.mealschedule.adapter.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "meal_slots")
public class MealSlotJpa {

    @Id
    private UUID id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Column(name = "order_index", nullable = false)
    private int orderIndex;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "meal_schedule_id", nullable = false)
    private MealScheduleJpa mealSchedule;

    protected MealSlotJpa() {
    }

    public MealSlotJpa(
            UUID id,
            String name,
            LocalTime startTime,
            LocalTime endTime,
            int orderIndex
    ) {
        this.id = id;
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.orderIndex = orderIndex;
    }

    void attachTo(MealScheduleJpa mealSchedule) {
        this.mealSchedule = mealSchedule;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public int getOrderIndex() {
        return orderIndex;
    }
}
