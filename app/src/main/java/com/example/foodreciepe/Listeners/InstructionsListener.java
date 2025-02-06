package com.example.foodreciepe.Listeners;

import com.example.foodreciepe.Models.InstructionsRespone;

import java.util.List;

public interface InstructionsListener {
    void didFetch(List<InstructionsRespone> response, String message);
    void didError(String message);
}
