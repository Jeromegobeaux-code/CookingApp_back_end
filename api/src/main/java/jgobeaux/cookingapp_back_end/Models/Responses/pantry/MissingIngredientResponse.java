package jgobeaux.cookingapp_back_end.Models.Responses.pantry;

import jgobeaux.cookingapp_back_end.enums.MeasurementUnit;

import java.math.BigDecimal;

public record MissingIngredientResponse(Long ingredientId, String name, BigDecimal quantity, MeasurementUnit unit) {
}
