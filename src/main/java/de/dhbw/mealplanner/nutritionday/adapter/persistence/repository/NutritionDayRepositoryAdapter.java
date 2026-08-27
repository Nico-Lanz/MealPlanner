package de.dhbw.mealplanner.nutritionday.adapter.persistence.repository;

import de.dhbw.mealplanner.nutritionday.adapter.persistence.entity.NutritionDayJpa;
import de.dhbw.mealplanner.nutritionday.adapter.persistence.mapper.NutritionDayJpaMapper;
import de.dhbw.mealplanner.nutritionday.application.port.out.INutritionDayRepositoryPort;
import de.dhbw.mealplanner.nutritionday.domain.model.NutritionDay;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class NutritionDayRepositoryAdapter implements INutritionDayRepositoryPort {

    private final INutritionDayJpaRepository nutritionDayJpaRepository;
    private final NutritionDayJpaMapper mapper;

    public NutritionDayRepositoryAdapter(
            INutritionDayJpaRepository nutritionDayJpaRepository,
            NutritionDayJpaMapper mapper
    ) {
        this.nutritionDayJpaRepository = nutritionDayJpaRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public NutritionDay save(NutritionDay nutritionDay) {
        NutritionDayJpa savedNutritionDay = nutritionDayJpaRepository.save(mapper.toJpa(nutritionDay));
        return mapper.toDomain(savedNutritionDay);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<NutritionDay> findById(UUID id) {
        return nutritionDayJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<NutritionDay> findByDate(LocalDate date) {
        return nutritionDayJpaRepository.findByDate(date).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NutritionDay> findAll() {
        return nutritionDayJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        nutritionDayJpaRepository.deleteById(id);
    }
}
