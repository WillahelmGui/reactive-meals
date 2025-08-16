package br.com.github.willahelmgui.infrastructure.controller.dto;

import jakarta.enterprise.inject.Default;
import jakarta.inject.Inject;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MealDto {

    public MealDto() {
    }

    @Inject
    public MealDto(String name, MealType type, Double price) {
        this.name = name;
        this.mealType = type;
        this.price = price;
    }

    private String name;
    private MealType mealType;
    private double price;
}
