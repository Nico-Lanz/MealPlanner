package de.dhbw.mealplanner.nutritionprogress.adapter.web.controller;

import de.dhbw.mealplanner.nutritionprogress.adapter.web.dto.NutritionProgressResponse;
import de.dhbw.mealplanner.nutritionprogress.adapter.web.mapper.NutritionProgressWebMapper;
import de.dhbw.mealplanner.nutritionprogress.application.port.in.INutritionProgressUseCases;
import de.dhbw.mealplanner.nutritionprogress.domain.model.NutritionProgress;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/nutrition-progress")
public final class NutritionProgressController {

    private final INutritionProgressUseCases nutritionProgressUseCases;
    private final NutritionProgressWebMapper mapper;

    public NutritionProgressController(
            INutritionProgressUseCases nutritionProgressUseCases,
            NutritionProgressWebMapper mapper
    ) {
        this.nutritionProgressUseCases = nutritionProgressUseCases;
        this.mapper = mapper;
    }

    @GetMapping("/date/{date}")
    public NutritionProgressResponse getProgressForDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        NutritionProgress progress = nutritionProgressUseCases.getProgressForDate(date);
        return mapper.toResponse(date, progress);
    }
}
