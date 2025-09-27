package com.example.wordle_game.repository;

import com.example.wordle_game.model.SixLetterWord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SLWRepository extends JpaRepository<SixLetterWord, String> {
}
