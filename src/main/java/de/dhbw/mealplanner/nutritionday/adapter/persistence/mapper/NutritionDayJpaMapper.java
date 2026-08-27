package de.dhbw.mealplanner.nutritionday.adapter.persistence.mapper;

import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.food.domain.vo.FoodAmount;
import de.dhbw.mealplanner.nutritionday.adapter.persistence.entity.MealEntryJpa;
import de.dhbw.mealplanner.nutritionday.adapter.persistence.entity.NutritionDayJpa;
import de.dhbw.mealplanner.nutritionday.domain.model.MealEntry;
import de.dhbw.mealplanner.nutritionday.domain.model.NutritionDay;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public final class NutritionDayJpaMapper {

    public NutritionDayJpa toJpa(NutritionDay nutritionDay) {
        NutritionDayJpa nutritionDayJpa = new NutritionDayJpa(nutritionDay.id(), nutritionDay.date());
        nutritionDay.entries().stream()
                .map(this::toJpa)
                .forEach(nutritionDayJpa::addEntry);
        return nutritionDayJpa;
    }

    public NutritionDay toDomain(NutritionDayJpa nutritionDayJpa) {
        List<MealEntry> entries = nutritionDayJpa.getEntries().stream()
                .map(this::toDomain)
                .toList();
        return NutritionDay.rehydrate(nutritionDayJpa.getId(), nutritionDayJpa.getDate(), entries);
    }

    private MealEntryJpa toJpa(MealEntry entry) {
        AbsoluteNutritionValues snapshot = entry.nutritionSnapshot();
        return new MealEntryJpa(
                entry.id(),
                entry.sourceId(),
                entry.sourceType(),
                entry.name(),
                entry.amount().grams(),
                snapshot.calories(),
                snapshot.protein(),
                snapshot.carbohydrates(),
                snapshot.fat(),
                entry.mealSlotId()
        );
    }

    private MealEntry toDomain(MealEntryJpa entryJpa) {
        FoodAmount amount = new FoodAmount(entryJpa.getAmountInGrams());
        AbsoluteNutritionValues snapshot = new AbsoluteNutritionValues(
                entryJpa.getCalories(),
                entryJpa.getProtein(),
                entryJpa.getCarbohydrates(),
                entryJpa.getFat()
        );
        return MealEntry.rehydrate(
                entryJpa.getId(),
                entryJpa.getSourceId(),
                entryJpa.getSourceType(),
                entryJpa.getName(),
                amount,
                snapshot,
                entryJpa.getMealSlotId()
        );
    }
}
