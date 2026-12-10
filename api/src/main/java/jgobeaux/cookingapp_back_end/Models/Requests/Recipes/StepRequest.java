package jgobeaux.cookingapp_back_end.Models.Requests.Recipes;

import jakarta.validation.constraints.NotBlank;

public record StepRequest(@NotBlank String instruction) {}
