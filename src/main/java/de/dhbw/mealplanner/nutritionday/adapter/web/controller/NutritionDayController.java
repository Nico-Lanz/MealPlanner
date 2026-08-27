package de.dhbw.mealplanner.nutritionday.adapter.web.controller;

import de.dhbw.mealplanner.nutritionday.adapter.web.dto.AddMealEntryRequest;
import de.dhbw.mealplanner.nutritionday.adapter.web.dto.CreateNutritionDayRequest;
import de.dhbw.mealplanner.nutritionday.adapter.web.dto.NutritionDayResponse;
import de.dhbw.mealplanner.nutritionday.adapter.web.mapper.NutritionDayWebMapper;
import de.dhbw.mealplanner.nutritionday.application.port.in.INutritionDayUseCases;
import de.dhbw.mealplanner.nutritionday.application.port.in.RemoveMealEntryCommand;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/nutrition-days")
public final class NutritionDayController {

    private final INutritionDayUseCases nutritionDayUseCases;
    private final NutritionDayWebMapper mapper;

    public NutritionDayController(
            INutritionDayUseCases nutritionDayUseCases,
            NutritionDayWebMapper mapper
    ) {
        this.nutritionDayUseCases = nutritionDayUseCases;
        this.mapper = mapper;
    }

    @GetMapping
    public List<NutritionDayResponse> getAllNutritionDays() {
        return mapper.toResponses(nutritionDayUseCases.getAllNutritionDays());
    }

    @GetMapping("/date/{date}")
    public NutritionDayResponse getNutritionDayByDate(@PathVariable LocalDate date) {
        return mapper.toResponse(nutritionDayUseCases.getNutritionDayByDate(date));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NutritionDayResponse createNutritionDay(
            @Valid @RequestBody CreateNutritionDayRequest request
    ) {
        return mapper.toResponse(nutritionDayUseCases.createNutritionDay(mapper.toCommand(request)));
    }

    @PostMapping("/{id}/entries")
    @ResponseStatus(HttpStatus.CREATED)
    public NutritionDayResponse addMealEntry(
            @PathVariable UUID id,
            @Valid @RequestBody AddMealEntryRequest request
    ) {
        return mapper.toResponse(nutritionDayUseCases.addMealEntry(mapper.toCommand(id, request)));
    }

    @DeleteMapping("/{id}/entries/{entryId}")
    public NutritionDayResponse removeMealEntry(
            @PathVariable UUID id,
            @PathVariable UUID entryId
    ) {
        return mapper.toResponse(
                nutritionDayUseCases.removeMealEntry(new RemoveMealEntryCommand(id, entryId))
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNutritionDay(@PathVariable UUID id) {
        nutritionDayUseCases.deleteNutritionDay(id);
    }
}
