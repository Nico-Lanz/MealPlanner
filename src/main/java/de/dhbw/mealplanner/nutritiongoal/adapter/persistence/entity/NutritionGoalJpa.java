package de.dhbw.mealplanner.nutritiongoal.adapter.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "nutrition_goals")
public class NutritionGoalJpa {

    @Id
    private UUID id;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal calories;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal protein;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal carbohydrates;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal fat;

    protected NutritionGoalJpa() {
    }

    public NutritionGoalJpa(
            UUID id,
            BigDecimal calories,
            BigDecimal protein,
            BigDecimal carbohydrates,
            BigDecimal fat
    ) {
        this.id = id;
        this.calories = calories;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fat = fat;
    }

    public UUID getId() {
        return id;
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
}
