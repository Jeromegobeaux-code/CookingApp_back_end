package jgobeaux.cookingapp_back_end.Models.Responses.Recipes;

import jgobeaux.cookingapp_back_end.enums.MesurementUnit;

import java.math.BigDecimal;

public record IngredientLineResponse(Long ingredientId, String name, BigDecimal quantity, MesurementUnit unit)
{

}

