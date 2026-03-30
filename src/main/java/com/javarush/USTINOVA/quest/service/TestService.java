package com.javarush.USTINOVA.quest.service;

import com.javarush.USTINOVA.quest.repository.GameRepository;
import com.javarush.USTINOVA.quest.model.Question;
import com.javarush.USTINOVA.quest.model.Answer;
import java.util.List;

public class TestService {

    private final GameRepository repository;

    public TestService() {
        this.repository = new GameRepository();
    }

    public Question getQuestion(int id) {
        return repository.getQuestion(id);
    }

    public List<Answer> getAnswers(int questionId) {
        return repository.getAnswers(questionId);
    }

    public List<Answer> getAnswersForPath(String path) {
        return repository.getAnswersForPath(path);
    }

    public String getResult(int answerId, String path) {
        List<Answer> answers = getAnswersForPath(path);
        for (Answer answer : answers) {
            if (answer.getId() == answerId) {
                return answer.getResult();
            }
        }
        return "Неизвестная специальность";
    }
}