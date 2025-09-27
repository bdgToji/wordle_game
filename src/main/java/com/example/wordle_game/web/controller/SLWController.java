package com.example.wordle_game.web.controller;

import com.example.wordle_game.model.SixLetterWord;
import com.example.wordle_game.service.SLWService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/words")
public class SLWController {
    private final SLWService slwService;

    public SLWController(SLWService slwService) {
        this.slwService = slwService;
    }

    @GetMapping
    public String getAllWords(Model model){
        model.addAttribute("words", slwService.findAll());
        return "showAll";
    }

    @GetMapping("/add-form")
    public String getAddPage(){
        return "addWord";
    }

    @PostMapping("/add")
    public String addWord(@RequestParam String word){
        slwService.createWord(word);
        return "redirect:/words";
    }

    @GetMapping("/edit-form/{id}")
    public String getEditPage(@PathVariable String id, Model model){
        if(slwService.findById(id).isPresent()){
            SixLetterWord slw = slwService.findById(id).get();
            model.addAttribute("slw", slw);
        }
        return "editWord";
    }

    @PostMapping("edit")
    public String editWord(@RequestParam(required = false) String id,
                           @RequestParam String word){
        slwService.editWord(id, word);
        return "redirect:/words";
    }

    @GetMapping("/guess-form")
    public String showGuessForm(Model model) {
//        List<String> boxes = (List<String>) model.asMap().get("boxes");
//        if (boxes == null) {
//            boxes = Arrays.asList("", "", "", "", "", "");
//        }
//        List<String> guessLetters = (List<String>) model.asMap().get("guessLetters");
//        if (guessLetters == null) {
//            guessLetters = Arrays.asList("", "", "", "", "", "");
//        }
//        model.addAttribute("boxes", boxes);
//        model.addAttribute("guessLetters", guessLetters);
        return "guessWord";
    }

//    @PostMapping("/guess")
//    public String guessWord(@RequestParam String word, RedirectAttributes redirectAttr, Model model){
//        List<String> boxes = slwService.returnMatchingCharacters(word);
//        redirectAttr.addFlashAttribute("boxes", boxes);
//        List<String> guessLetters = word.chars()
//                .mapToObj(c -> String.valueOf((char)c))
//                .collect(Collectors.toList());
//        redirectAttr.addFlashAttribute("guessLetters", guessLetters);
//        return "redirect:guess-form";
//    }

//    @PostMapping("/guess")
//    @ResponseBody
//    public List<String> guessWord(@RequestBody Map<String, String> payload) {
//        String word = payload.get("word");
//        return slwService.returnMatchingCharacters(word);
//    }
}
