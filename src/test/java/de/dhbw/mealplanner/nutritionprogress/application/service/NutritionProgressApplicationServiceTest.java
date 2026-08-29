package de.dhbw.mealplanner.nutritionprogress.application.service;

import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.food.domain.vo.FoodAmount;
import de.dhbw.mealplanner.nutritionday.application.port.out.INutritionDayRepositoryPort;
import de.dhbw.mealplanner.nutritionday.domain.model.MealEntry;
import de.dhbw.mealplanner.nutritionday.domain.model.MealEntrySourceType;
import de.dhbw.mealplanner.nutritionday.domain.model.NutritionDay;
import de.dhbw.mealplanner.nutritiongoal.application.port.out.INutritionGoalRepositoryPort;
import de.dhbw.mealplanner.nutritiongoal.domain.model.NutritionGoal;
import de.dhbw.mealplanner.nutritiongoal.domain.vo.NutritionTargets;
import de.dhbw.mealplanner.nutritionprogress.domain.model.NutritionProgress;
import de.dhbw.mealplanner.nutritionprogress.domain.service.NutritionProgressService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NutritionProgressApplicationServiceTest {

    @Mock
    private INutritionDayRepositoryPort nutritionDayRepository;

    @Mock
    private INutritionGoalRepositoryPort nutritionGoalRepository;

    @Test
    void getProgressForDateUsesRepositoriesAndCalculatesProgress() {
        LocalDate date = LocalDate.of(2026, 8, 30);
        MealEntry mealEntry = MealEntry.createNew(
                UUID.fromString("00000000-0000-0000-0000-000000000001"),
                MealEntrySourceType.FOOD,
                "Test Food",
                new FoodAmount(new BigDecimal("100.00")),
                new AbsoluteNutritionValues(
                        new BigDecimal("1000.00"),
                        new BigDecimal("50.00"),
                        new BigDecimal("100.00"),
                        new BigDecimal("25.00")
                ),
                null
        );
        NutritionDay nutritionDay = NutritionDay.rehydrate(
                UUID.fromString("00000000-0000-0000-0000-000000000002"),
                date,
                List.of(mealEntry)
        );
        NutritionGoal nutritionGoal = NutritionGoal.rehydrate(
                UUID.fromString("00000000-0000-0000-0000-000000000003"),
                new NutritionTargets(
                        new BigDecimal("2000.00"),
                        new BigDecimal("100.00"),
                        new BigDecimal("200.00"),
                        new BigDecimal("50.00")
                )
        );
        when(nutritionDayRepository.findByDate(date)).thenReturn(Optional.of(nutritionDay));
        when(nutritionGoalRepository.findCurrent()).thenReturn(Optional.of(nutritionGoal));
        NutritionProgressApplicationService service = new NutritionProgressApplicationService(
                nutritionDayRepository,
                nutritionGoalRepository,
                new NutritionProgressService()
        );

        NutritionProgress progress = service.getProgressForDate(date);

        assertEquals(new BigDecimal("1000.00"), progress.consumedCalories());
        assertEquals(new BigDecimal("2000.00"), progress.targetCalories());
        assertEquals(new BigDecimal("1000.00"), progress.remainingCalories());
        assertEquals(new BigDecimal("50.00"), progress.caloriesProgressPercent());
        assertEquals(new BigDecimal("50.00"), progress.consumedProtein());
        assertEquals(new BigDecimal("50.00"), progress.remainingProtein());
        assertEquals(new BigDecimal("50.00"), progress.proteinProgressPercent());
        verify(nutritionDayRepository, times(1)).findByDate(date);
        verify(nutritionGoalRepository, times(1)).findCurrent();
    }
}
