package de.dhbw.mealplanner.food.application.port.out;

import de.dhbw.mealplanner.food.domain.model.Food;
import de.dhbw.mealplanner.food.domain.vo.FoodName;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IFoodRepositoryPort {

    Food save(Food food);

    Optional<Food> findById(UUID id);

    List<Food> findAll();

    void deleteById(UUID id);

    boolean existsByName(FoodName name);
}
