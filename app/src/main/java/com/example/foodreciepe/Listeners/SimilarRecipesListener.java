package com.example.foodreciepe.Listeners;

import com.example.foodreciepe.Models.SimilarRecipeRespone;

import java.util.List;

public interface SimilarRecipesListener {
    void didFetch(List<SimilarRecipeRespone> response, String message);
    void didError(String message);
}
