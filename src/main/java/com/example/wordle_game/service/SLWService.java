package com.example.wordle_game.service;

import com.example.wordle_game.model.SixLetterWord;

import java.util.List;
import java.util.Optional;

public interface SLWService {
    List<String> returnMatchingCharacters(String word);
    List<SixLetterWord> findAll();
    Optional<SixLetterWord> findById(String id);
    SixLetterWord createWord(String word);
    SixLetterWord editWord(String id, String word);
    void deleteWord(String id);
}
