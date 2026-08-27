package de.dhbw.mealplanner.nutritionday.domain.model;

import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

public final class NutritionDay {

    private static final AbsoluteNutritionValues ZERO_NUTRITION = new AbsoluteNutritionValues(
            new BigDecimal("0.00"),
            new BigDecimal("0.00"),
            new BigDecimal("0.00"),
            new BigDecimal("0.00")
    );

    private final UUID id;
    private final LocalDate date;
    private final List<MealEntry> entries;

    private NutritionDay(UUID id, LocalDate date, List<MealEntry> entries) {
        if (id == null) {
            throw new IllegalArgumentException("Nutrition day id must not be null");
        }
        if (date == null) {
            throw new IllegalArgumentException("Nutrition day date must not be null");
        }
        if (entries == null) {
            throw new IllegalArgumentException("Nutrition day entries must not be null");
        }

        ensureUniqueEntryIds(entries);

        this.id = id;
        this.date = date;
        this.entries = List.copyOf(entries);
    }

    public static NutritionDay createNew(LocalDate date) {
        return new NutritionDay(UUID.randomUUID(), date, List.of());
    }

    public static NutritionDay rehydrate(UUID id, LocalDate date, List<MealEntry> entries) {
        return new NutritionDay(id, date, entries);
    }

    public NutritionDay addEntry(MealEntry entry) {
        if (entry == null) {
            throw new IllegalArgumentException("Meal entry must not be null");
        }
        if (entries.stream().anyMatch(existingEntry -> existingEntry.id().equals(entry.id()))) {
            throw new IllegalArgumentException("Meal entry id already exists: " + entry.id());
        }

        List<MealEntry> updatedEntries = new ArrayList<>(entries);
        updatedEntries.add(entry);
        return new NutritionDay(id, date, updatedEntries);
    }

    public NutritionDay removeEntry(UUID mealEntryId) {
        if (mealEntryId == null) {
            throw new IllegalArgumentException("Meal entry id must not be null");
        }
        if (entries.stream().noneMatch(entry -> entry.id().equals(mealEntryId))) {
            throw new IllegalArgumentException("Meal entry not found: " + mealEntryId);
        }

        List<MealEntry> updatedEntries = entries.stream()
                .filter(entry -> !entry.id().equals(mealEntryId))
                .toList();
        return new NutritionDay(id, date, updatedEntries);
    }

    public AbsoluteNutritionValues calculateTotalNutrition() {
        return entries.stream()
                .map(MealEntry::nutritionSnapshot)
                .reduce(ZERO_NUTRITION, AbsoluteNutritionValues::add);
    }

    public UUID id() {
        return id;
    }

    public LocalDate date() {
        return date;
    }

    public List<MealEntry> entries() {
        return entries;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof NutritionDay nutritionDay)) {
            return false;
        }
        return id.equals(nutritionDay.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    private static void ensureUniqueEntryIds(List<MealEntry> entries) {
        HashSet<UUID> entryIds = new HashSet<>();
        for (MealEntry entry : entries) {
            if (entry == null) {
                throw new IllegalArgumentException("Nutrition day entries must not contain null");
            }
            if (!entryIds.add(entry.id())) {
                throw new IllegalArgumentException("Meal entry id already exists: " + entry.id());
            }
        }
    }
}
