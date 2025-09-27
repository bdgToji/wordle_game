package com.example.wordle_game.repository;

import com.example.wordle_game.model.SixLetterWordDate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface SLWDateRepository extends JpaRepository<SixLetterWordDate, String> {
    SixLetterWordDate findSixLetterWordDateByDate(LocalDate date);
}
