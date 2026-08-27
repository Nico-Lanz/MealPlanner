CREATE TABLE recipes (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE UNIQUE INDEX uq_recipes_name_ignore_case
    ON recipes (LOWER(name));

CREATE TABLE recipe_ingredients (
    id UUID PRIMARY KEY,
    recipe_id UUID NOT NULL,
    food_id UUID NOT NULL,
    amount_in_grams NUMERIC(12, 2) NOT NULL,
    CONSTRAINT chk_recipe_ingredients_amount_positive CHECK (amount_in_grams > 0),
    CONSTRAINT fk_recipe_ingredients_recipe
        FOREIGN KEY (recipe_id) REFERENCES recipes(id) ON DELETE CASCADE
);
