package com.example.onlineexaminationsystem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class QuestionServiceTest {

    @Test
    void addedSubjectCanReceiveQuestions() {
        QuestionService questionService = new QuestionService();

        String exam = questionService.addSubject("Computer Networks");

        assertEquals("computer-networks", exam);
        assertEquals("Computer Networks", questionService.getExams().get(exam));
        assertTrue(questionService.getQuestions(exam).isEmpty());

        questionService.addQuestion(exam, "What does LAN stand for?", "Local Area Network",
                "Large Access Node", "Long Area Network", "Local Access Number", "A");

        assertEquals(1, questionService.getQuestions(exam).size());
    }

    @Test
    void addSubjectRejectsBlankAndDuplicateNames() {
        QuestionService questionService = new QuestionService();

        assertThrows(IllegalArgumentException.class, () -> questionService.addSubject(" "));
        assertThrows(IllegalArgumentException.class, () -> questionService.addSubject("Data Structures"));
    }
}
