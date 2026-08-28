package de.dhbw.mealplanner.nutritiongoal.application.service;

import de.dhbw.mealplanner.nutritiongoal.application.port.in.CreateNutritionGoalCommand;
import de.dhbw.mealplanner.nutritiongoal.application.port.in.INutritionGoalUseCases;
import de.dhbw.mealplanner.nutritiongoal.application.port.in.UpdateNutritionGoalCommand;
import de.dhbw.mealplanner.nutritiongoal.application.port.out.INutritionGoalRepositoryPort;
import de.dhbw.mealplanner.nutritiongoal.domain.model.NutritionGoal;
import de.dhbw.mealplanner.nutritiongoal.domain.vo.NutritionTargets;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class NutritionGoalService implements INutritionGoalUseCases {

    private final INutritionGoalRepositoryPort nutritionGoalRepository;

    public NutritionGoalService(INutritionGoalRepositoryPort nutritionGoalRepository) {
        this.nutritionGoalRepository = Objects.requireNonNull(nutritionGoalRepository);
    }

    @Override
    public NutritionGoal getCurrentNutritionGoal() {
        return findCurrentNutritionGoal();
    }

    @Override
    public NutritionGoal createNutritionGoal(CreateNutritionGoalCommand command) {
        Objects.requireNonNull(command);

        if (nutritionGoalRepository.findCurrent().isPresent()) {
            throw new NutritionGoalAlreadyExistsException();
        }

        NutritionTargets targets = targetsFrom(command);
        return nutritionGoalRepository.save(NutritionGoal.createNew(targets));
    }

    @Override
    public NutritionGoal updateNutritionGoal(UpdateNutritionGoalCommand command) {
        Objects.requireNonNull(command);

        NutritionGoal nutritionGoal = findCurrentNutritionGoal();
        NutritionTargets targets = targetsFrom(command);
        return nutritionGoalRepository.save(nutritionGoal.withTargets(targets));
    }

    @Override
    public void deleteCurrentNutritionGoal() {
        findCurrentNutritionGoal();
        nutritionGoalRepository.deleteCurrent();
    }

    private NutritionGoal findCurrentNutritionGoal() {
        return nutritionGoalRepository.findCurrent()
                .orElseThrow(NutritionGoalNotFoundException::new);
    }

    private static NutritionTargets targetsFrom(CreateNutritionGoalCommand command) {
        return new NutritionTargets(
                command.calories(),
                command.protein(),
                command.carbohydrates(),
                command.fat()
        );
    }

    private static NutritionTargets targetsFrom(UpdateNutritionGoalCommand command) {
        return new NutritionTargets(
                command.calories(),
                command.protein(),
                command.carbohydrates(),
                command.fat()
        );
    }
}
