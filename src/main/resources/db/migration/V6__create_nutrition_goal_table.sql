CREATE TABLE nutrition_goals (
    id UUID PRIMARY KEY,
    calories NUMERIC(12, 2) NOT NULL,
    protein NUMERIC(12, 2) NOT NULL,
    carbohydrates NUMERIC(12, 2) NOT NULL,
    fat NUMERIC(12, 2) NOT NULL,
    CONSTRAINT chk_nutrition_goals_calories_non_negative CHECK (calories >= 0),
    CONSTRAINT chk_nutrition_goals_protein_non_negative CHECK (protein >= 0),
    CONSTRAINT chk_nutrition_goals_carbohydrates_non_negative CHECK (carbohydrates >= 0),
    CONSTRAINT chk_nutrition_goals_fat_non_negative CHECK (fat >= 0)
);
