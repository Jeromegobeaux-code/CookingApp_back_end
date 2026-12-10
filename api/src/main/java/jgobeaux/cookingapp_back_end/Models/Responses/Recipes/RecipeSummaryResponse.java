package jgobeaux.cookingapp_back_end.Models.Responses.Recipes;

import java.util.List;

public record RecipeSummaryResponse(
        Long id, String title, String description,
        int preparationTime, int cookingTime, int totalTime,
        int servings, List<TagsResponse> tags, AuthorResponse author
) {}
