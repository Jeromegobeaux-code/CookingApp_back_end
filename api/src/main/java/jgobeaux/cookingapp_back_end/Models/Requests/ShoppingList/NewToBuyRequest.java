package jgobeaux.cookingapp_back_end.Models.Requests.ShoppingList;

import java.math.BigDecimal;

public record NewToBuyRequest(Long ingredientId, BigDecimal quantity) {
}
