package com.example.wordle_game.web.restcontroller;

import com.example.wordle_game.model.SixLetterWord;
import com.example.wordle_game.service.SLWDateService;
import com.example.wordle_game.service.SLWService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/words")
public class SLWRestController {
    private final SLWService slwService;
    private final SLWDateService slwDateService;

    public SLWRestController(SLWService slwService, SLWDateService slwDateService) {
        this.slwService = slwService;
        this.slwDateService = slwDateService;
    }

    @GetMapping
    public List<SixLetterWord> getAllWords(){
        return slwService.findAll();
    }

    @PostMapping("guess")
    public List<String> guessWord(@RequestParam String word){
        return slwService.returnMatchingCharacters(word);
    }

    @GetMapping("/shuffle")
    public void shuffle(){
        slwDateService.shuffleAndSetDates();
    }

    @GetMapping("/today")
    public SixLetterWord getTodaySlw(){
        return slwDateService.getTodaySlw();
    }
}
