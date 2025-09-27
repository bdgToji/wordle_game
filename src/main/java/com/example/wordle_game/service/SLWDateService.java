package com.example.wordle_game.service;

import com.example.wordle_game.model.SixLetterWord;
import com.example.wordle_game.model.SixLetterWordDate;

import java.util.List;

public interface SLWDateService {
    void shuffleAndSetDates();
    SixLetterWord getTodaySlw();
    List<SixLetterWordDate> findAll();
    void deleteAll();
}
