package br.com.github.willahelmgui.application.service;

import br.com.github.willahelmgui.infrastructure.controller.dto.MealDto;
import br.com.github.willahelmgui.infrastructure.controller.dto.MealType;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ApplicationScoped
public class MealServiceImpl implements MealService {

    @Override
    public MealDto getMealByName(String mealName) {
        return new MealDto("Avocado Toast", MealType.BREAKFAST, 10.00);
    }

    @Override
    public void insertMeal(MealDto mealDto) {
        System.out.println("Inserting meal: " + mealDto);
    }

    @Override
    public void deleteMeal(String mealName) {
        System.out.println("Deleting meal: " + mealName);
    }
}
