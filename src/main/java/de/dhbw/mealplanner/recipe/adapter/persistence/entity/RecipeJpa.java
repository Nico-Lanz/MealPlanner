package de.dhbw.mealplanner.recipe.adapter.persistence.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "recipes")
public class RecipeJpa {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RecipeIngredientJpa> ingredients = new ArrayList<>();

    protected RecipeJpa() {
    }

    public RecipeJpa(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addIngredient(RecipeIngredientJpa ingredient) {
        ingredients.add(ingredient);
        ingredient.attachTo(this);
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<RecipeIngredientJpa> getIngredients() {
        return ingredients;
    }
}
