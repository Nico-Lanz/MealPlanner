package de.dhbw.mealplanner.mealschedule.adapter.web.controller;

import de.dhbw.mealplanner.mealschedule.adapter.web.dto.AddMealSlotRequest;
import de.dhbw.mealplanner.mealschedule.adapter.web.dto.MealScheduleResponse;
import de.dhbw.mealplanner.mealschedule.adapter.web.dto.MealSlotResponse;
import de.dhbw.mealplanner.mealschedule.adapter.web.dto.UpdateMealSlotRequest;
import de.dhbw.mealplanner.mealschedule.adapter.web.mapper.MealScheduleWebMapper;
import de.dhbw.mealplanner.mealschedule.application.port.in.IMealScheduleUseCases;
import de.dhbw.mealplanner.mealschedule.application.port.in.RemoveMealSlotCommand;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/meal-schedule")
public final class MealScheduleController {

    private final IMealScheduleUseCases mealScheduleUseCases;
    private final MealScheduleWebMapper mapper;

    public MealScheduleController(
            IMealScheduleUseCases mealScheduleUseCases,
            MealScheduleWebMapper mapper
    ) {
        this.mealScheduleUseCases = mealScheduleUseCases;
        this.mapper = mapper;
    }

    @GetMapping
    public MealScheduleResponse getCurrentMealSchedule() {
        return mapper.toResponse(mealScheduleUseCases.getCurrentMealSchedule());
    }

    @PostMapping("/default")
    @ResponseStatus(HttpStatus.CREATED)
    public MealScheduleResponse createDefaultMealSchedule() {
        return mapper.toResponse(mealScheduleUseCases.createDefaultMealSchedule());
    }

    @PostMapping("/slots")
    @ResponseStatus(HttpStatus.CREATED)
    public MealScheduleResponse addMealSlot(
            @Valid @RequestBody AddMealSlotRequest request
    ) {
        return mapper.toResponse(
                mealScheduleUseCases.addMealSlot(mapper.toCommand(request))
        );
    }

    @PatchMapping("/slots/{slotId}")
    public MealScheduleResponse updateMealSlot(
            @PathVariable UUID slotId,
            @Valid @RequestBody UpdateMealSlotRequest request
    ) {
        return mapper.toResponse(
                mealScheduleUseCases.updateMealSlot(mapper.toCommand(slotId, request))
        );
    }

    @DeleteMapping("/slots/{slotId}")
    public MealScheduleResponse removeMealSlot(@PathVariable UUID slotId) {
        return mapper.toResponse(
                mealScheduleUseCases.removeMealSlot(new RemoveMealSlotCommand(slotId))
        );
    }

    @GetMapping("/slot-for-time/{time}")
    public ResponseEntity<MealSlotResponse> findMealSlotForTime(
            @PathVariable LocalTime time
    ) {
        return mealScheduleUseCases.findMealSlotForTime(time)
                .map(mapper::toResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
