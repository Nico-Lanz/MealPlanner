package de.dhbw.mealplanner.nutritionday.adapter.persistence.entity;

import de.dhbw.mealplanner.nutritionday.domain.model.MealEntrySourceType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "meal_entries")
public class MealEntryJpa {

    @Id
    private UUID id;

    @Column(name = "source_id", nullable = false)
    private UUID sourceId;

    @Enumerated(EnumType.STRING)
    @Column(name = "source_type", nullable = false, length = 20)
    private MealEntrySourceType sourceType;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(name = "amount_in_grams", nullable = false, precision = 12, scale = 2)
    private BigDecimal amountInGrams;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal calories;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal protein;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal carbohydrates;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal fat;

    @Column(name = "meal_slot_id")
    private UUID mealSlotId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "nutrition_day_id", nullable = false)
    private NutritionDayJpa nutritionDay;

    protected MealEntryJpa() {
    }

    public MealEntryJpa(
            UUID id,
            UUID sourceId,
            MealEntrySourceType sourceType,
            String name,
            BigDecimal amountInGrams,
            BigDecimal calories,
            BigDecimal protein,
            BigDecimal carbohydrates,
            BigDecimal fat,
            UUID mealSlotId
    ) {
        this.id = id;
        this.sourceId = sourceId;
        this.sourceType = sourceType;
        this.name = name;
        this.amountInGrams = amountInGrams;
        this.calories = calories;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fat = fat;
        this.mealSlotId = mealSlotId;
    }

    void attachTo(NutritionDayJpa nutritionDay) {
        this.nutritionDay = nutritionDay;
    }

    public UUID getId() {
        return id;
    }

    public UUID getSourceId() {
        return sourceId;
    }

    public MealEntrySourceType getSourceType() {
        return sourceType;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getAmountInGrams() {
        return amountInGrams;
    }

    public BigDecimal getCalories() {
        return calories;
    }

    public BigDecimal getProtein() {
        return protein;
    }

    public BigDecimal getCarbohydrates() {
        return carbohydrates;
    }

    public BigDecimal getFat() {
        return fat;
    }

    public UUID getMealSlotId() {
        return mealSlotId;
    }
}
