package de.dhbw.mealplanner.mealschedule.domain.vo;

import java.time.LocalTime;

public record TimeWindow(LocalTime start, LocalTime end) {

    public TimeWindow {
        if (start == null) {
            throw new IllegalArgumentException("Time window start must not be null");
        }
        if (end == null) {
            throw new IllegalArgumentException("Time window end must not be null");
        }
    }

    public boolean contains(LocalTime time) {
        if (time == null) {
            throw new IllegalArgumentException("Time must not be null");
        }
        if (start.equals(end)) {
            return true;
        }
        if (start.isBefore(end)) {
            return !time.isBefore(start) && time.isBefore(end);
        }
        return !time.isBefore(start) || time.isBefore(end);
    }
}
