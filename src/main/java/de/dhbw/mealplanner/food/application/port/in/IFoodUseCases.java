package de.dhbw.mealplanner.food.application.port.in;

import de.dhbw.mealplanner.food.domain.model.Food;

import java.util.List;
import java.util.UUID;

public interface IFoodUseCases {

    List<Food> getAllFoods();

    Food getFoodById(UUID id);

    Food createFood(CreateFoodCommand command);

    Food updateFood(UpdateFoodCommand command);

    Food setFoodFavorite(SetFoodFavoriteCommand command);

    void deleteFood(UUID id);
}
