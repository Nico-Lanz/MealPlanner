package de.dhbw.mealplanner.food.adapter.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "foods")
public class FoodJpa {

    @Id
    private UUID id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal calories;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal protein;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal carbohydrates;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal fat;

    @Column(nullable = false)
    private boolean favorite;

    protected FoodJpa() {
    }

    public FoodJpa(
            UUID id,
            String name,
            BigDecimal calories,
            BigDecimal protein,
            BigDecimal carbohydrates,
            BigDecimal fat,
            boolean favorite
    ) {
        this.id = id;
        this.name = name;
        this.calories = calories;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fat = fat;
        this.favorite = favorite;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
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

    public boolean isFavorite() {
        return favorite;
    }
}
