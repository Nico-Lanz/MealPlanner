package de.dhbw.mealplanner.food.adapter.web.controller;

import de.dhbw.mealplanner.food.adapter.web.dto.CreateFoodRequest;
import de.dhbw.mealplanner.food.adapter.web.dto.FoodResponse;
import de.dhbw.mealplanner.food.adapter.web.dto.SetFoodFavoriteRequest;
import de.dhbw.mealplanner.food.adapter.web.dto.UpdateFoodRequest;
import de.dhbw.mealplanner.food.adapter.web.mapper.FoodWebMapper;
import de.dhbw.mealplanner.food.application.port.in.IFoodUseCases;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/foods")
public final class FoodController {

    private final IFoodUseCases foodUseCases;
    private final FoodWebMapper mapper;

    public FoodController(IFoodUseCases foodUseCases, FoodWebMapper mapper) {
        this.foodUseCases = foodUseCases;
        this.mapper = mapper;
    }

    @GetMapping
    public List<FoodResponse> getAllFoods() {
        return mapper.toResponses(foodUseCases.getAllFoods());
    }

    @GetMapping("/{id}")
    public FoodResponse getFoodById(@PathVariable UUID id) {
        return mapper.toResponse(foodUseCases.getFoodById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FoodResponse createFood(@Valid @RequestBody CreateFoodRequest request) {
        return mapper.toResponse(foodUseCases.createFood(mapper.toCommand(request)));
    }

    @PutMapping("/{id}")
    public FoodResponse updateFood(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateFoodRequest request
    ) {
        return mapper.toResponse(foodUseCases.updateFood(mapper.toCommand(id, request)));
    }

    @PatchMapping("/{id}/favorite")
    public FoodResponse setFoodFavorite(
            @PathVariable UUID id,
            @Valid @RequestBody SetFoodFavoriteRequest request
    ) {
        return mapper.toResponse(foodUseCases.setFoodFavorite(mapper.toCommand(id, request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFood(@PathVariable UUID id) {
        foodUseCases.deleteFood(id);
    }
}
