package com.example.wordle_game.service.impl;

import com.example.wordle_game.model.SixLetterWord;
import com.example.wordle_game.repository.SLWRepository;
import com.example.wordle_game.service.SLWDateService;
import com.example.wordle_game.service.SLWService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SLWServiceImpl implements SLWService {

    private final SLWRepository slwRepository;
    private final SLWDateService slwDateService;

    public SLWServiceImpl(SLWRepository slwRepository, SLWDateService slwDateService){
        this.slwRepository = slwRepository;
        this.slwDateService = slwDateService;
    }

    private boolean isLetterPresent(SixLetterWord slw, Character charToMatch){
        String word = slw.getWord();
        for (int i=0; i<word.length(); i++){
            if(Character.toUpperCase(word.charAt(i)) == charToMatch){
                return true;
            }
        }
        return false;
    }

    @Override
    public List<String> returnMatchingCharacters(String word) {
        //SixLetterWord todaySlw = new SixLetterWord('V', 'E', 'S', 'S', 'E', 'L');
        SixLetterWord todaySlw = slwDateService.getTodaySlw();
        List<String> matchingLetters = new ArrayList<>();
        int i = 0;
        for (Character letter: todaySlw.getLetters()){
            if(letter.equals(Character.toUpperCase(word.charAt(i)))){
                matchingLetters.add("greenBox");
            }
            else if (isLetterPresent(todaySlw, Character.toUpperCase(word.charAt(i)))){
                matchingLetters.add("yellowBox");
            }
            else{
                matchingLetters.add("redBox");
            }
            i++;
        }
        return matchingLetters;
    }

    @Override
    public List<SixLetterWord> findAll() {
        return slwRepository.findAll();
    }

    @Override
    public Optional<SixLetterWord> findById(String id) {
        return slwRepository.findById(id);
    }

    @Override
    public SixLetterWord createWord(String word) {
        SixLetterWord slw = new SixLetterWord(word.charAt(0), word.charAt(1), word.charAt(2), word.charAt(3), word.charAt(4), word.charAt(5));
        return slwRepository.save(slw);
    }

    @Override
    public SixLetterWord editWord(String id, String word) {
        SixLetterWord slw = slwRepository.findById(id).orElseThrow();
        slw.setL1(Character.toUpperCase(word.charAt(0)));
        slw.setL2(Character.toUpperCase(word.charAt(1)));
        slw.setL3(Character.toUpperCase(word.charAt(2)));
        slw.setL4(Character.toUpperCase(word.charAt(3)));
        slw.setL5(Character.toUpperCase(word.charAt(4)));
        slw.setL6(Character.toUpperCase(word.charAt(5)));
        slwRepository.save(slw);
        return slw;
    }

    @Override
    public void deleteWord(String id) {
        SixLetterWord slw = slwRepository.findById(id).orElseThrow();
        slwRepository.delete(slw);
    }
}
