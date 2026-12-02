package com.example.onlineexaminationsystem;

import java.util.HashMap;
import java.util.Map;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class AnswerService {

    private Map<Integer, String> studentAnswers = new HashMap<>();

    public void saveAnswer(int questionId, String answer) {
        studentAnswers.put(questionId, answer);
    }

    public Map<Integer, String> getAnswers() {
        return studentAnswers;
    }

    public int calculateMarks(List<Question> questions) {

        int marks = 0;

        for (Question q : questions) {

            String selectedAnswer = studentAnswers.get(q.getId());

            if (selectedAnswer != null &&
                selectedAnswer.equalsIgnoreCase(q.getCorrectAnswer())) {

                marks++;
            }
        }

        return marks;
    }

    public void clearAnswers() {
        studentAnswers.clear();
    }
}