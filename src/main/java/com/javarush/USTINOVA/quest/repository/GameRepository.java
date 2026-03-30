package com.javarush.USTINOVA.quest.repository;

import com.javarush.USTINOVA.quest.model.Question;
import com.javarush.USTINOVA.quest.model.Answer;
import java.util.*;

public class GameRepository {

    private static final Map<Integer, Question> questions = new HashMap<>();
    private static final Map<Integer, List<Answer>> answers = new HashMap<>();

    static {
        questions.put(1, new Question(1, "Что Вам больше нравится: «Frontend» или «Backend?"));

        List<Answer> answers1 = new ArrayList<>();
        answers1.add(new Answer(11, "«Frontend» (визуальная часть)", "frontend"));
        answers1.add(new Answer(12, "«Backend» (логика и данные)", "backend"));
        answers.put(1, answers1);

        questions.put(2, new Question(2, "Какая специализация Вас привлекает?"));

        List<Answer> answers2Frontend = new ArrayList<>();
        answers2Frontend.add(new Answer(21, "UI Developer", "UI Developer"));
        answers2Frontend.add(new Answer(22, "JavaScript Application Developer", "JavaScript Application Developer"));
        answers.put(2, answers2Frontend);

        List<Answer> answers2Backend = new ArrayList<>();
        answers2Backend.add(new Answer(21, "API Developer", "API Developer"));
        answers2Backend.add(new Answer(22, "Database Developer", "Database Developer"));
        answers.put(3, answers2Backend);
    }


    public Question getQuestion(int id) {
        return questions.get(id);
    }

    public List<Answer> getAnswers(int questionId) {
        return answers.get(questionId);
    }

    public List<Answer> getAnswersForPath(String path) {
        if ("frontend".equals(path)) {
            return answers.get(2);
        } else {
            return answers.get(3);
        }
    }
}