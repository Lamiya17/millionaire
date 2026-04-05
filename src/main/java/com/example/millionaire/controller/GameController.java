package com.example.millionaire.controller;

import com.example.millionaire.dto.QuestionDTO;
import com.example.millionaire.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/game")
public class GameController {

    @Autowired
    private GameService gameService;

    @GetMapping("/question")
    public QuestionDTO getQuestion(@RequestParam int id) {
        return gameService.getQuestion(id);
    }

    @PostMapping("/answer")
    public String answerQuestion(@RequestParam int playerId,
                                 @RequestParam int questionId,
                                 @RequestParam String answer) {
        return gameService.answer(playerId, questionId, answer);
    }
    @GetMapping("/5050")

    public String fiftyFifty(@RequestParam int playerId,
                             @RequestParam int questionId) {
        return gameService.fiftyfifty(playerId, questionId);
    }

    @GetMapping("/phone")
    public String phoneAFriend(@RequestParam int playerId,
                              @RequestParam int questionId) {
        return gameService.call(playerId, questionId);
    }

    @GetMapping("/audience")
    public String askTheAudience(@RequestParam int playerId,
                                @RequestParam int questionId) {
        return gameService.audience(playerId, questionId);
    }
}
