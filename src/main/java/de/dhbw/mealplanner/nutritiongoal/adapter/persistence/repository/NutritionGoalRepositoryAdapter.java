package de.dhbw.mealplanner.nutritiongoal.adapter.persistence.repository;

import de.dhbw.mealplanner.nutritiongoal.adapter.persistence.entity.NutritionGoalJpa;
import de.dhbw.mealplanner.nutritiongoal.adapter.persistence.mapper.NutritionGoalJpaMapper;
import de.dhbw.mealplanner.nutritiongoal.application.port.out.INutritionGoalRepositoryPort;
import de.dhbw.mealplanner.nutritiongoal.domain.model.NutritionGoal;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public class NutritionGoalRepositoryAdapter implements INutritionGoalRepositoryPort {

    private final INutritionGoalJpaRepository nutritionGoalJpaRepository;
    private final NutritionGoalJpaMapper mapper;

    public NutritionGoalRepositoryAdapter(
            INutritionGoalJpaRepository nutritionGoalJpaRepository,
            NutritionGoalJpaMapper mapper
    ) {
        this.nutritionGoalJpaRepository = nutritionGoalJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public NutritionGoal save(NutritionGoal nutritionGoal) {
        NutritionGoalJpa savedGoal = nutritionGoalJpaRepository.save(mapper.toJpa(nutritionGoal));
        return mapper.toDomain(savedGoal);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<NutritionGoal> findCurrent() {
        return nutritionGoalJpaRepository.findFirstByOrderByIdAsc().map(mapper::toDomain);
    }

    @Override
    @Transactional
    public void deleteCurrent() {
        nutritionGoalJpaRepository.findFirstByOrderByIdAsc()
                .ifPresent(nutritionGoalJpaRepository::delete);
    }
}
