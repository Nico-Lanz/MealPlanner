package de.dhbw.mealplanner.recipe.adapter.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "recipe_ingredients")
public class RecipeIngredientJpa {

    @Id
    private UUID id;

    @Column(name = "food_id", nullable = false)
    private UUID foodId;

    @Column(name = "amount_in_grams", nullable = false, precision = 12, scale = 2)
    private BigDecimal amountInGrams;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "recipe_id", nullable = false)
    private RecipeJpa recipe;

    protected RecipeIngredientJpa() {
    }

    public RecipeIngredientJpa(UUID id, UUID foodId, BigDecimal amountInGrams) {
        this.id = id;
        this.foodId = foodId;
        this.amountInGrams = amountInGrams;
    }

    void attachTo(RecipeJpa recipe) {
        this.recipe = recipe;
    }

    public UUID getId() {
        return id;
    }

    public UUID getFoodId() {
        return foodId;
    }

    public BigDecimal getAmountInGrams() {
        return amountInGrams;
    }
}
