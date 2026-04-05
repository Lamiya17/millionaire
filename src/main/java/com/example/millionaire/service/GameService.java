package com.example.millionaire.service;

import com.example.millionaire.dto.QuestionDTO;
import com.example.millionaire.entity.Player;
import com.example.millionaire.entity.Question;
import com.example.millionaire.repository.PlayerRepository;
import com.example.millionaire.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class GameService {
    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public QuestionDTO getQuestion(int id) {

        Question question = questionRepository.findById(id).orElseThrow();

        QuestionDTO questionDTO = new QuestionDTO();
        questionDTO.setId(question.getId());
        questionDTO.setQuestionText(question.getQuestionText());
        questionDTO.setOptionA(question.getOptionA());
        questionDTO.setOptionB(question.getOptionB());
        questionDTO.setOptionC(question.getOptionC());
        questionDTO.setOptionD(question.getOptionD());

        return questionDTO;
    }

    public String answer(int playerId, int questionId, String answer) {

        Player player = playerRepository.findById(playerId).orElseThrow();
        Question question = questionRepository.findById(questionId).orElseThrow();

        if (question.getCorrectOption().equalsIgnoreCase(answer)) {
            player.setScore(player.getScore() + 1);
            playerRepository.save(player);
            return "Correct!";
        } else {
            return "Wrong!";
        }
    }

    public String fiftyfifty(int questonId,int playerId) {

        Player player = playerRepository.findById(questonId).orElseThrow();
        Question question = questionRepository.findById(questonId).orElseThrow();
        Random random = new Random();

        if(player.isHelpfiftyfifty()){
            return "You have already used 50-50 help.";
        }

        player.setHelpfiftyfifty(true);

        String correctOption = question.getCorrectOption();

        List <String> wrongs =new ArrayList();
        if(!"A".equals(correctOption)) wrongs.add("A");
        if(!"B".equals(correctOption)) wrongs.add("B");
        if(!"C".equals(correctOption)) wrongs.add("C");
        if(!"D".equals(correctOption)) wrongs.add("D");

        int wrongIndex=random.nextInt(wrongs.size());
        String wrongOption=wrongs.get(wrongIndex);

        List<String> remainingOptions = new ArrayList<>();
        remainingOptions.add(correctOption);
        remainingOptions.add(wrongOption);

        int chosenIndex=random.nextInt(remainingOptions.size());
        String chosenOption=remainingOptions.get(chosenIndex);

        if(chosenOption.equals(correctOption)){
            player.setScore(player.getScore() + 1);
            playerRepository.save(player);
            return chosenOption + " is correct!";
        }else{
            playerRepository.save(player);
            return chosenOption + " is wrong!";
        }
    }

    public String call(int playerId, int questionId) {

        Player player = playerRepository.findById(playerId).orElseThrow();

        if(player.isHelpphone()){
        return "You have already used Phone a Friend help.";
        }

        player.setHelpphone(true);
        playerRepository.save(player);

        String[] option={"A","B","C","D"};
        Random rand = new Random();

        String friendAnswer = option[rand.nextInt(option.length)];
        return friendAnswer;
    }

    public String audience(int playerId, int questionId) {

        Player player = playerRepository.findById(playerId).orElseThrow();
        Question question = questionRepository.findById(questionId).orElseThrow();
        Random random = new Random();

        if(player.isHelpaudience()){
            return "You have already used Ask the Audience help.";
        }

        player.setHelpaudience(true);

        int a = random.nextInt(100);
        int b = random.nextInt(100 );
        int c = random.nextInt(100 );
        int d =random.nextInt(100);

        int max = a;
        String selectedOption = "A";
        if(b>max){
            max=b;
            selectedOption="B";
        }
        if(c>max){
            max=c;
            selectedOption="C";
    }
        if(d>max){
            max=d;
            selectedOption="D";
        }

       String correctOption = question.getCorrectOption();

        if(selectedOption.equals(correctOption)){
            player.setScore(player.getScore() + 1);
            playerRepository.save(player);
            return "Audience suggests " + selectedOption + " which is correct!";
        }else{
            playerRepository.save(player);
            return "Audience suggests " + selectedOption + " which is wrong!";
        }
    }
}
