package de.dhbw.mealplanner.nutritionday.application.service;

import de.dhbw.mealplanner.food.application.port.out.IFoodRepositoryPort;
import de.dhbw.mealplanner.food.application.service.FoodNotFoundException;
import de.dhbw.mealplanner.food.domain.model.Food;
import de.dhbw.mealplanner.food.domain.vo.AbsoluteNutritionValues;
import de.dhbw.mealplanner.food.domain.vo.FoodAmount;
import de.dhbw.mealplanner.mealschedule.application.port.in.IMealScheduleUseCases;
import de.dhbw.mealplanner.mealschedule.application.service.MealScheduleNotFoundException;
import de.dhbw.mealplanner.mealschedule.domain.model.MealSlot;
import de.dhbw.mealplanner.nutritionday.application.port.in.AddMealEntryCommand;
import de.dhbw.mealplanner.nutritionday.application.port.in.CreateNutritionDayCommand;
import de.dhbw.mealplanner.nutritionday.application.port.in.INutritionDayUseCases;
import de.dhbw.mealplanner.nutritionday.application.port.in.RemoveMealEntryCommand;
import de.dhbw.mealplanner.nutritionday.application.port.out.INutritionDayRepositoryPort;
import de.dhbw.mealplanner.nutritionday.domain.model.MealEntry;
import de.dhbw.mealplanner.nutritionday.domain.model.MealEntrySourceType;
import de.dhbw.mealplanner.nutritionday.domain.model.NutritionDay;
import de.dhbw.mealplanner.recipe.application.port.in.IRecipeUseCases;
import de.dhbw.mealplanner.recipe.domain.model.Recipe;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class NutritionDayService implements INutritionDayUseCases {

    private static final int NUTRITION_SCALE = 2;

    private final INutritionDayRepositoryPort nutritionDayRepository;
    private final IFoodRepositoryPort foodRepository;
    private final IRecipeUseCases recipeUseCases;
    private final IMealScheduleUseCases mealScheduleUseCases;

    public NutritionDayService(
            INutritionDayRepositoryPort nutritionDayRepository,
            IFoodRepositoryPort foodRepository,
            IRecipeUseCases recipeUseCases,
            IMealScheduleUseCases mealScheduleUseCases
    ) {
        this.nutritionDayRepository = Objects.requireNonNull(nutritionDayRepository);
        this.foodRepository = Objects.requireNonNull(foodRepository);
        this.recipeUseCases = Objects.requireNonNull(recipeUseCases);
        this.mealScheduleUseCases = Objects.requireNonNull(mealScheduleUseCases);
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

        FoodAmount amount = new FoodAmount(command.amountInGrams());
        return switch (command.sourceType()) {
            case FOOD -> createFoodMealEntry(command.sourceId(), amount, command.consumedAt());
            case RECIPE -> createRecipeMealEntry(command.sourceId(), amount, command.consumedAt());
        };
    }

    private MealEntry createFoodMealEntry(UUID foodId, FoodAmount amount, LocalTime consumedAt) {
        Food food = foodRepository.findById(foodId)
                .orElseThrow(() -> new FoodNotFoundException(foodId));
        AbsoluteNutritionValues nutritionSnapshot = food.nutritionValuesPer100g().scaleTo(amount);
        UUID mealSlotId = findMealSlotId(consumedAt);

        return MealEntry.createNew(
                food.id(),
                MealEntrySourceType.FOOD,
                food.name().name(),
                amount,
                nutritionSnapshot,
                mealSlotId
        );
    }

    private MealEntry createRecipeMealEntry(UUID recipeId, FoodAmount amount, LocalTime consumedAt) {
        Recipe recipe = recipeUseCases.getRecipeById(recipeId);
        BigDecimal totalWeight = recipeUseCases.calculateTotalWeight(recipeId);
        if (totalWeight.signum() == 0) {
            throw new IllegalStateException("Recipe total weight must be greater than zero");
        }

        AbsoluteNutritionValues totalNutrition = recipeUseCases.calculateNutrition(recipeId);
        AbsoluteNutritionValues nutritionSnapshot = scaleNutrition(
                totalNutrition,
                amount.grams(),
                totalWeight
        );
        UUID mealSlotId = findMealSlotId(consumedAt);

        return MealEntry.createNew(
                recipe.id(),
                MealEntrySourceType.RECIPE,
                recipe.name().name(),
                amount,
                nutritionSnapshot,
                mealSlotId
        );
    }

    private UUID findMealSlotId(LocalTime consumedAt) {
        LocalTime effectiveConsumedAt = consumedAt != null ? consumedAt : LocalTime.now();

        try {
            return mealScheduleUseCases.findMealSlotForTime(effectiveConsumedAt)
                    .map(MealSlot::id)
                    .orElse(null);
        } catch (MealScheduleNotFoundException exception) {
            return null;
        }
    }

    private AbsoluteNutritionValues scaleNutrition(
            AbsoluteNutritionValues nutrition,
            BigDecimal consumedWeight,
            BigDecimal totalWeight
    ) {
        return new AbsoluteNutritionValues(
                scaleNutritionValue(nutrition.calories(), consumedWeight, totalWeight),
                scaleNutritionValue(nutrition.protein(), consumedWeight, totalWeight),
                scaleNutritionValue(nutrition.carbohydrates(), consumedWeight, totalWeight),
                scaleNutritionValue(nutrition.fat(), consumedWeight, totalWeight)
        );
    }

    private BigDecimal scaleNutritionValue(
            BigDecimal value,
            BigDecimal consumedWeight,
            BigDecimal totalWeight
    ) {
        return value
                .multiply(consumedWeight)
                .divide(totalWeight, NUTRITION_SCALE, RoundingMode.HALF_UP);
    }
}
