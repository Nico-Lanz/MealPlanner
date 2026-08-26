package de.dhbw.mealplanner.food.adapter.persistence.mapper;

import de.dhbw.mealplanner.food.adapter.persistence.entity.FoodJpa;
import de.dhbw.mealplanner.food.domain.model.Food;
import de.dhbw.mealplanner.food.domain.vo.FoodName;
import de.dhbw.mealplanner.food.domain.vo.NutritionValuesPer100g;
import org.springframework.stereotype.Component;

@Component
public final class FoodJpaMapper {

    public FoodJpa toJpa(Food food) {
        NutritionValuesPer100g nutritionValues = food.nutritionValuesPer100g();

        return new FoodJpa(
                food.id(),
                food.name().name(),
                nutritionValues.calories(),
                nutritionValues.protein(),
                nutritionValues.carbohydrates(),
                nutritionValues.fat(),
                food.favorite()
        );
    }

    public Food toDomain(FoodJpa foodJpa) {
        FoodName name = new FoodName(foodJpa.getName());
        NutritionValuesPer100g nutritionValues = new NutritionValuesPer100g(
                foodJpa.getCalories(),
                foodJpa.getProtein(),
                foodJpa.getCarbohydrates(),
                foodJpa.getFat()
        );

        return Food.rehydrate(
                foodJpa.getId(),
                name,
                nutritionValues,
                foodJpa.isFavorite()
        );
    }
}
