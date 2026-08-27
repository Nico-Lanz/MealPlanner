CREATE TABLE nutrition_days (
    id UUID PRIMARY KEY,
    date DATE NOT NULL UNIQUE
);

CREATE TABLE meal_entries (
    id UUID PRIMARY KEY,
    nutrition_day_id UUID NOT NULL,
    source_id UUID NOT NULL,
    source_type VARCHAR(20) NOT NULL,
    name VARCHAR(100) NOT NULL,
    amount_in_grams NUMERIC(12, 2) NOT NULL CHECK (amount_in_grams > 0),
    calories NUMERIC(12, 2) NOT NULL CHECK (calories >= 0),
    protein NUMERIC(12, 2) NOT NULL CHECK (protein >= 0),
    carbohydrates NUMERIC(12, 2) NOT NULL CHECK (carbohydrates >= 0),
    fat NUMERIC(12, 2) NOT NULL CHECK (fat >= 0),
    meal_slot_id UUID NULL,
    CONSTRAINT fk_meal_entries_nutrition_day
        FOREIGN KEY (nutrition_day_id)
        REFERENCES nutrition_days (id)
        ON DELETE CASCADE,
    CONSTRAINT chk_meal_entries_source_type
        CHECK (source_type IN ('FOOD', 'RECIPE'))
);
