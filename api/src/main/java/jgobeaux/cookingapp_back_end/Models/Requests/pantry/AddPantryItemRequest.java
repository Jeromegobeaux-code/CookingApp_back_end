package jgobeaux.cookingapp_back_end.Models.Requests.pantry;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AddPantryItemRequest(
        @NotNull Long ingredientId,
        @NotNull @Positive BigDecimal quantity,
        LocalDate expirationDate) {
}
