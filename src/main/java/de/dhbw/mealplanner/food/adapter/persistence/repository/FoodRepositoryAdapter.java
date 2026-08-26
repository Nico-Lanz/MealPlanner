package de.dhbw.mealplanner.food.adapter.persistence.repository;

import de.dhbw.mealplanner.food.adapter.persistence.entity.FoodJpa;
import de.dhbw.mealplanner.food.adapter.persistence.mapper.FoodJpaMapper;
import de.dhbw.mealplanner.food.application.port.out.IFoodRepositoryPort;
import de.dhbw.mealplanner.food.domain.model.Food;
import de.dhbw.mealplanner.food.domain.vo.FoodName;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public final class FoodRepositoryAdapter implements IFoodRepositoryPort {

    private final IFoodJpaRepository foodJpaRepository;
    private final FoodJpaMapper mapper;

    public FoodRepositoryAdapter(IFoodJpaRepository foodJpaRepository, FoodJpaMapper mapper) {
        this.foodJpaRepository = foodJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Food save(Food food) {
        FoodJpa savedFood = foodJpaRepository.save(mapper.toJpa(food));
        return mapper.toDomain(savedFood);
    }

    @Override
    public Optional<Food> findById(UUID id) {
        return foodJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Food> findAll() {
        return foodJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        foodJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByName(FoodName name) {
        return foodJpaRepository.existsByNameIgnoreCase(name.name());
    }
}
