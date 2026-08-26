package de.dhbw.mealplanner.food.adapter.web.mapper;

import de.dhbw.mealplanner.food.adapter.web.dto.CreateFoodRequest;
import de.dhbw.mealplanner.food.adapter.web.dto.FoodResponse;
import de.dhbw.mealplanner.food.adapter.web.dto.SetFoodFavoriteRequest;
import de.dhbw.mealplanner.food.adapter.web.dto.UpdateFoodRequest;
import de.dhbw.mealplanner.food.application.port.in.CreateFoodCommand;
import de.dhbw.mealplanner.food.application.port.in.SetFoodFavoriteCommand;
import de.dhbw.mealplanner.food.application.port.in.UpdateFoodCommand;
import de.dhbw.mealplanner.food.domain.model.Food;
import de.dhbw.mealplanner.food.domain.vo.NutritionValuesPer100g;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public final class FoodWebMapper {

    public CreateFoodCommand toCommand(CreateFoodRequest request) {
        return new CreateFoodCommand(
                request.name(),
                request.calories(),
                request.protein(),
                request.carbohydrates(),
                request.fat()
        );
    }

    public UpdateFoodCommand toCommand(UUID id, UpdateFoodRequest request) {
        return new UpdateFoodCommand(
                id,
                request.name(),
                request.calories(),
                request.protein(),
                request.carbohydrates(),
                request.fat()
        );
    }

    public SetFoodFavoriteCommand toCommand(UUID id, SetFoodFavoriteRequest request) {
        return new SetFoodFavoriteCommand(id, request.favorite());
    }

    public FoodResponse toResponse(Food food) {
        NutritionValuesPer100g nutritionValues = food.nutritionValuesPer100g();

        return new FoodResponse(
                food.id(),
                food.name().name(),
                nutritionValues.calories(),
                nutritionValues.protein(),
                nutritionValues.carbohydrates(),
                nutritionValues.fat(),
                food.favorite()
        );
    }

    public List<FoodResponse> toResponses(List<Food> foods) {
        return foods.stream().map(this::toResponse).toList();
    }
}
