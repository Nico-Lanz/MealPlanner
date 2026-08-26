CREATE TABLE foods (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    calories NUMERIC(12, 2) NOT NULL,
    protein NUMERIC(12, 2) NOT NULL,
    carbohydrates NUMERIC(12, 2) NOT NULL,
    fat NUMERIC(12, 2) NOT NULL,
    favorite BOOLEAN NOT NULL
);

CREATE UNIQUE INDEX ux_foods_name_lower ON foods (LOWER(name));
