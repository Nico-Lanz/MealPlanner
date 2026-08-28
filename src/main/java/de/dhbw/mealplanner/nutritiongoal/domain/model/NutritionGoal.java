package de.dhbw.mealplanner.nutritiongoal.domain.model;

import de.dhbw.mealplanner.nutritiongoal.domain.vo.NutritionTargets;

import java.util.UUID;

public final class NutritionGoal {

    private final UUID id;
    private final NutritionTargets targets;

    private NutritionGoal(UUID id, NutritionTargets targets) {
        if (id == null) {
            throw new IllegalArgumentException("Nutrition goal id must not be null");
        }
        if (targets == null) {
            throw new IllegalArgumentException("Nutrition targets must not be null");
        }

        this.id = id;
        this.targets = targets;
    }

    public static NutritionGoal createNew(NutritionTargets targets) {
        return new NutritionGoal(UUID.randomUUID(), targets);
    }

    public static NutritionGoal rehydrate(UUID id, NutritionTargets targets) {
        return new NutritionGoal(id, targets);
    }

    public NutritionGoal withTargets(NutritionTargets targets) {
        return new NutritionGoal(id, targets);
    }

    public UUID id() {
        return id;
    }

    public NutritionTargets targets() {
        return targets;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof NutritionGoal goal)) {
            return false;
        }
        return id.equals(goal.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
