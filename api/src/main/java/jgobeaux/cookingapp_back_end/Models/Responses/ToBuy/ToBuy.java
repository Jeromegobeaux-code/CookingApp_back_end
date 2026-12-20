package jgobeaux.cookingapp_back_end.Models.Responses.ToBuy;

import java.math.BigDecimal;

public record ToBuy(Long id, String name, BigDecimal quantity, String unit) {
}
