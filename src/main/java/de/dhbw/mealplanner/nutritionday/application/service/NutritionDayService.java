package de.dhbw.mealplanner.nutritionday.application.service;

import de.dhbw.mealplanner.food.application.port.out.IFoodRepositoryPort;
import de.dhbw.mealplanner.food.application.service.FoodNotFoundException;
import de.dhbw.mealplanner.food.domain.model.Food;
import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.food.domain.vo.FoodAmount;
import de.dhbw.mealplanner.nutritionday.application.port.in.AddMealEntryCommand;
import de.dhbw.mealplanner.nutritionday.application.port.in.CreateNutritionDayCommand;
import de.dhbw.mealplanner.nutritionday.application.port.in.INutritionDayUseCases;
import de.dhbw.mealplanner.nutritionday.application.port.in.RemoveMealEntryCommand;
import de.dhbw.mealplanner.nutritionday.application.port.out.INutritionDayRepositoryPort;
import de.dhbw.mealplanner.nutritionday.domain.model.MealEntry;
import de.dhbw.mealplanner.nutritionday.domain.model.MealEntrySourceType;
import de.dhbw.mealplanner.nutritionday.domain.model.NutritionDay;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class NutritionDayService implements INutritionDayUseCases {

    private final INutritionDayRepositoryPort nutritionDayRepository;
    private final IFoodRepositoryPort foodRepository;

    public NutritionDayService(
            INutritionDayRepositoryPort nutritionDayRepository,
            IFoodRepositoryPort foodRepository
    ) {
        this.nutritionDayRepository = Objects.requireNonNull(nutritionDayRepository);
        this.foodRepository = Objects.requireNonNull(foodRepository);
    }

    @Override
    public NutritionDay getNutritionDayByDate(LocalDate date) {
        return nutritionDayRepository.findByDate(date)
                .orElseThrow(() -> new NutritionDayNotFoundException(date));
    }

    @Override
    public List<NutritionDay> getAllNutritionDays() {
        return nutritionDayRepository.findAll();
    }

    @Override
    public NutritionDay createNutritionDay(CreateNutritionDayCommand command) {
        Objects.requireNonNull(command);

        LocalDate date = command.date();
        if (date == null) {
            throw new IllegalArgumentException("Nutrition day date must not be null");
        }
        if (nutritionDayRepository.findByDate(date).isPresent()) {
            throw new NutritionDayAlreadyExistsException(date);
        }

        return nutritionDayRepository.save(NutritionDay.createNew(date));
    }

    @Override
    public NutritionDay addMealEntry(AddMealEntryCommand command) {
        Objects.requireNonNull(command);

        NutritionDay nutritionDay = findNutritionDay(command.nutritionDayId());
        MealEntry mealEntry = createMealEntry(command);
        return nutritionDayRepository.save(nutritionDay.addEntry(mealEntry));
    }

    @Override
    public NutritionDay removeMealEntry(RemoveMealEntryCommand command) {
        Objects.requireNonNull(command);

        NutritionDay nutritionDay = findNutritionDay(command.nutritionDayId());
        if (nutritionDay.entries().stream()
                .noneMatch(entry -> entry.id().equals(command.mealEntryId()))) {
            throw new MealEntryNotFoundException(
                    command.nutritionDayId(),
                    command.mealEntryId()
            );
        }

        return nutritionDayRepository.save(nutritionDay.removeEntry(command.mealEntryId()));
    }

    @Override
    public void deleteNutritionDay(UUID id) {
        nutritionDayRepository.deleteById(id);
    }

    private NutritionDay findNutritionDay(UUID id) {
        return nutritionDayRepository.findById(id)
                .orElseThrow(() -> new NutritionDayNotFoundException(id));
    }

    private MealEntry createMealEntry(AddMealEntryCommand command) {
        if (command.sourceType() == null) {
            throw new IllegalArgumentException("Meal entry source type must not be null");
        }
        if (command.sourceType() == MealEntrySourceType.RECIPE) {
            throw new IllegalStateException("Recipe meal entries are not supported yet");
        }

        Food food = foodRepository.findById(command.sourceId())
                .orElseThrow(() -> new FoodNotFoundException(command.sourceId()));
        FoodAmount amount = new FoodAmount(command.amountInGrams());
        AbsoluteNutritionValues nutritionSnapshot = food.nutritionValuesPer100g().scaleTo(amount);

        return MealEntry.createNew(
                food.id(),
                MealEntrySourceType.FOOD,
                food.name().name(),
                amount,
                nutritionSnapshot,
                null
        );
    }
}
