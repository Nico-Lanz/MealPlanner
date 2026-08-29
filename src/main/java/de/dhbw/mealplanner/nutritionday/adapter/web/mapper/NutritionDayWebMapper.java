package de.dhbw.mealplanner.nutritionday.adapter.web.mapper;

import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.nutritionday.adapter.web.dto.AddMealEntryRequest;
import de.dhbw.mealplanner.nutritionday.adapter.web.dto.CreateNutritionDayRequest;
import de.dhbw.mealplanner.nutritionday.adapter.web.dto.MealEntryResponse;
import de.dhbw.mealplanner.nutritionday.adapter.web.dto.NutritionDayResponse;
import de.dhbw.mealplanner.nutritionday.application.port.in.AddMealEntryCommand;
import de.dhbw.mealplanner.nutritionday.application.port.in.CreateNutritionDayCommand;
import de.dhbw.mealplanner.nutritionday.domain.model.MealEntry;
import de.dhbw.mealplanner.nutritionday.domain.model.NutritionDay;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public final class NutritionDayWebMapper {

    public CreateNutritionDayCommand toCommand(CreateNutritionDayRequest request) {
        return new CreateNutritionDayCommand(request.date());
    }

    public AddMealEntryCommand toCommand(UUID nutritionDayId, AddMealEntryRequest request) {
        return new AddMealEntryCommand(
                nutritionDayId,
                request.sourceId(),
                request.sourceType(),
                null,
                request.amountInGrams(),
                request.consumedAt()
        );
    }

    public NutritionDayResponse toResponse(NutritionDay nutritionDay) {
        AbsoluteNutritionValues totalNutrition = nutritionDay.calculateTotalNutrition();

        return new NutritionDayResponse(
                nutritionDay.id(),
                nutritionDay.date(),
                nutritionDay.entries().stream().map(this::toResponse).toList(),
                totalNutrition.calories(),
                totalNutrition.protein(),
                totalNutrition.carbohydrates(),
                totalNutrition.fat()
        );
    }

    public List<NutritionDayResponse> toResponses(List<NutritionDay> nutritionDays) {
        return nutritionDays.stream().map(this::toResponse).toList();
    }

    public MealEntryResponse toResponse(MealEntry mealEntry) {
        AbsoluteNutritionValues nutrition = mealEntry.nutritionSnapshot();

        return new MealEntryResponse(
                mealEntry.id(),
                mealEntry.sourceId(),
                mealEntry.sourceType(),
                mealEntry.name(),
                mealEntry.amount().grams(),
                nutrition.calories(),
                nutrition.protein(),
                nutrition.carbohydrates(),
                nutrition.fat(),
                mealEntry.mealSlotId()
        );
    }
}
