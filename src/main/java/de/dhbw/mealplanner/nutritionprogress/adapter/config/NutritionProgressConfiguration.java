package de.dhbw.mealplanner.nutritionprogress.adapter.config;

import de.dhbw.mealplanner.nutritionprogress.domain.service.NutritionProgressService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NutritionProgressConfiguration {

    @Bean
    NutritionProgressService nutritionProgressService() {
        return new NutritionProgressService();
    }
}
