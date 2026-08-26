package de.dhbw.mealplanner.food.application.service;

import de.dhbw.mealplanner.food.application.port.in.CreateFoodCommand;
import de.dhbw.mealplanner.food.application.port.in.IFoodUseCases;
import de.dhbw.mealplanner.food.application.port.in.SetFoodFavoriteCommand;
import de.dhbw.mealplanner.food.application.port.in.UpdateFoodCommand;
import de.dhbw.mealplanner.food.application.port.out.IFoodRepositoryPort;
import de.dhbw.mealplanner.food.domain.model.Food;
import de.dhbw.mealplanner.food.domain.vo.FoodName;
import de.dhbw.mealplanner.food.domain.vo.NutritionValuesPer100g;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public final class FoodService implements IFoodUseCases {

    private final IFoodRepositoryPort foodRepository;

    public FoodService(IFoodRepositoryPort foodRepository) {
        this.foodRepository = Objects.requireNonNull(foodRepository);
    }

    @Override
    public List<Food> getAllFoods() {
        return foodRepository.findAll();
    }

    @Override
    public Food getFoodById(UUID id) {
        return findFood(id);
    }

    @Override
    public Food createFood(CreateFoodCommand command) {
        Objects.requireNonNull(command);

        FoodName name = new FoodName(command.name());
        if (foodRepository.existsByName(name)) {
            throw new IllegalArgumentException("Food name already exists: " + name.name());
        }

        NutritionValuesPer100g nutritionValues = nutritionValuesFrom(command);
        return foodRepository.save(Food.createNew(name, nutritionValues));
    }

    @Override
    public Food updateFood(UpdateFoodCommand command) {
        Objects.requireNonNull(command);

        Food existingFood = findFood(command.id());
        FoodName name = new FoodName(command.name());
        NutritionValuesPer100g nutritionValues = nutritionValuesFrom(command);

        Food updatedFood = existingFood
                .withName(name)
                .withNutritionValuesPer100g(nutritionValues);
        return foodRepository.save(updatedFood);
    }

    @Override
    public Food setFoodFavorite(SetFoodFavoriteCommand command) {
        Objects.requireNonNull(command);

        Food food = findFood(command.id());
        return foodRepository.save(food.withFavorite(command.favorite()));
    }

    @Override
    public void deleteFood(UUID id) {
        foodRepository.deleteById(id);
    }

    private Food findFood(UUID id) {
        return foodRepository.findById(id)
                .orElseThrow(() -> new FoodNotFoundException(id));
    }

    private static NutritionValuesPer100g nutritionValuesFrom(CreateFoodCommand command) {
        return new NutritionValuesPer100g(
                command.calories(),
                command.protein(),
                command.carbohydrates(),
                command.fat()
        );
    }

    private static NutritionValuesPer100g nutritionValuesFrom(UpdateFoodCommand command) {
        return new NutritionValuesPer100g(
                command.calories(),
                command.protein(),
                command.carbohydrates(),
                command.fat()
        );
    }
}
