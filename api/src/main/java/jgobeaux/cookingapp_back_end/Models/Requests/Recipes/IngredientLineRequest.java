package jgobeaux.cookingapp_back_end.Models.Requests.Recipes;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jgobeaux.cookingapp_back_end.enums.MeasurementUnit;

import java.math.BigDecimal;

public record IngredientLineRequest(
        @NotNull Long ingredientId,
        @NotNull @Positive BigDecimal quantity,
        @NotNull MeasurementUnit unit
) {}
