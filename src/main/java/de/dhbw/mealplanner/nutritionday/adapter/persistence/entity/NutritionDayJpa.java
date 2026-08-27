package de.dhbw.mealplanner.nutritionday.adapter.persistence.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "nutrition_days")
public class NutritionDayJpa {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private LocalDate date;

    @OneToMany(mappedBy = "nutritionDay", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MealEntryJpa> entries = new ArrayList<>();

    protected NutritionDayJpa() {
    }

    public NutritionDayJpa(UUID id, LocalDate date) {
        this.id = id;
        this.date = date;
    }

    public void addEntry(MealEntryJpa entry) {
        entries.add(entry);
        entry.attachTo(this);
    }

    public UUID getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<MealEntryJpa> getEntries() {
        return entries;
    }
}
