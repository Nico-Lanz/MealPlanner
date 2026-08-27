CREATE TABLE meal_schedules (
    id UUID PRIMARY KEY
);

CREATE TABLE meal_slots (
    id UUID PRIMARY KEY,
    meal_schedule_id UUID NOT NULL,
    name VARCHAR(50) NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    order_index INTEGER NOT NULL,
    CONSTRAINT uq_meal_slots_schedule_order UNIQUE (meal_schedule_id, order_index),
    CONSTRAINT chk_meal_slots_order_non_negative CHECK (order_index >= 0),
    CONSTRAINT fk_meal_slots_schedule
        FOREIGN KEY (meal_schedule_id) REFERENCES meal_schedules(id) ON DELETE CASCADE
);
