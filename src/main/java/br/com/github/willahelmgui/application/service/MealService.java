package br.com.github.willahelmgui.application.service;


import br.com.github.willahelmgui.infrastructure.controller.dto.MealDto;

public interface MealService {

    MealDto getMealByName(String mealName);

    void insertMeal(MealDto mealDto);

    void deleteMeal(String mealName);
}
