package de.dhbw.mealplanner.mealschedule.adapter.persistence.repository;

import de.dhbw.mealplanner.mealschedule.adapter.persistence.entity.MealScheduleJpa;
import de.dhbw.mealplanner.mealschedule.adapter.persistence.mapper.MealScheduleJpaMapper;
import de.dhbw.mealplanner.mealschedule.application.port.out.IMealScheduleRepositoryPort;
import de.dhbw.mealplanner.mealschedule.domain.model.MealSchedule;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class MealScheduleRepositoryAdapter implements IMealScheduleRepositoryPort {

    private final IMealScheduleJpaRepository mealScheduleJpaRepository;
    private final MealScheduleJpaMapper mapper;

    public MealScheduleRepositoryAdapter(
            IMealScheduleJpaRepository mealScheduleJpaRepository,
            MealScheduleJpaMapper mapper
    ) {
        this.mealScheduleJpaRepository = mealScheduleJpaRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public MealSchedule save(MealSchedule mealSchedule) {
        MealScheduleJpa savedSchedule = mealScheduleJpaRepository.save(
                mapper.toJpa(mealSchedule)
        );
        return mapper.toDomain(savedSchedule);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MealSchedule> findById(UUID id) {
        return mealScheduleJpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MealSchedule> findAll() {
        return mealScheduleJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MealSchedule> findCurrent() {
        return mealScheduleJpaRepository.findFirstByOrderByIdAsc().map(mapper::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        mealScheduleJpaRepository.deleteById(id);
    }
}
