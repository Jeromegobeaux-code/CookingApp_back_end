package jgobeaux.cookingapp_back_end.models;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UpdatePantryItemCommand(
        @NonNull Long id,
        @NotNull @Positive BigDecimal quantity,
        LocalDate expirationDate
) {
}
