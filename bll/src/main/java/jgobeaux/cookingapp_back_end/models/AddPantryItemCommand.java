package jgobeaux.cookingapp_back_end.models;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AddPantryItemCommand(
        @NotNull Long ingredientId,
        @NotNull @Positive BigDecimal quantity,
        LocalDate expirationDate
) {
}
