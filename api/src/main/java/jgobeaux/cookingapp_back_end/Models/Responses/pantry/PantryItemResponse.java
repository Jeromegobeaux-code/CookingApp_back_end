package jgobeaux.cookingapp_back_end.Models.Responses.pantry;

import jgobeaux.cookingapp_back_end.enums.MeasurementUnit;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PantryItemResponse(
        Long id, Long ingredientId, String ingredientName, String category,
        BigDecimal quantity, LocalDate expirationDate, MeasurementUnit unit)
{

}
