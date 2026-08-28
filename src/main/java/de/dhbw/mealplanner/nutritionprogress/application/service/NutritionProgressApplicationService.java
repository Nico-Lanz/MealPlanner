package de.dhbw.mealplanner.nutritionprogress.application.service;

import de.dhbw.mealplanner.nutritionday.application.port.out.INutritionDayRepositoryPort;
import de.dhbw.mealplanner.nutritionday.domain.model.NutritionDay;
import de.dhbw.mealplanner.nutritiongoal.application.port.out.INutritionGoalRepositoryPort;
import de.dhbw.mealplanner.nutritiongoal.application.service.NutritionGoalNotFoundException;
import de.dhbw.mealplanner.nutritiongoal.domain.model.NutritionGoal;
import de.dhbw.mealplanner.nutritionprogress.application.port.in.INutritionProgressUseCases;
import de.dhbw.mealplanner.nutritionprogress.domain.model.NutritionProgress;
import de.dhbw.mealplanner.nutritionprogress.domain.service.NutritionProgressService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Objects;

@Service
public final class NutritionProgressApplicationService implements INutritionProgressUseCases {

    private final INutritionDayRepositoryPort nutritionDayRepository;
    private final INutritionGoalRepositoryPort nutritionGoalRepository;
    private final NutritionProgressService nutritionProgressService;

    public NutritionProgressApplicationService(
            INutritionDayRepositoryPort nutritionDayRepository,
            INutritionGoalRepositoryPort nutritionGoalRepository,
            NutritionProgressService nutritionProgressService
    ) {
        this.nutritionDayRepository = Objects.requireNonNull(nutritionDayRepository);
        this.nutritionGoalRepository = Objects.requireNonNull(nutritionGoalRepository);
        this.nutritionProgressService = Objects.requireNonNull(nutritionProgressService);
    }

    @Override
    public NutritionProgress getProgressForDate(LocalDate date) {
        Objects.requireNonNull(date, "Date must not be null");

        NutritionDay nutritionDay = nutritionDayRepository.findByDate(date)
                .orElseGet(() -> NutritionDay.createNew(date));
        NutritionGoal nutritionGoal = nutritionGoalRepository.findCurrent()
                .orElseThrow(NutritionGoalNotFoundException::new);

        return nutritionProgressService.calculate(nutritionDay, nutritionGoal);
    }
}
