package com.example.demo.controller;

// src/main/java/com/example/demo/controller/QuizController.java


import com.example.demo.model.AnswerOption;
import com.example.demo.model.Quiz;
import com.example.demo.model.QuizResult;
import com.example.demo.repository.AnswerOptionRepository;
import com.example.demo.repository.QuizRepository;
import com.example.demo.repository.QuizResultRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class QuizController {

    private final QuizRepository quizRepository;
    private final QuizResultRepository quizResultRepository;
    private final AnswerOptionRepository answerOptionRepository;
    private final ObjectMapper objectMapper;

    public QuizController(
            QuizRepository quizRepository,
            QuizResultRepository quizResultRepository,
            AnswerOptionRepository answerOptionRepository,
            ObjectMapper objectMapper
    ) {
        this.quizRepository = quizRepository;
        this.quizResultRepository = quizResultRepository;
        this.answerOptionRepository = answerOptionRepository;
        this.objectMapper = objectMapper;
    }
    // List quizzes for a course
    // GET /api/courses/{courseId}/quizzes
    @GetMapping("/courses/{courseId}/quizzes")
    public List<Quiz> getQuizzesByCourse(@PathVariable Long courseId) {
        return quizRepository.findByCourseId(courseId);
    }

    // Full quiz with questions and answer options
    // GET /api/quizzes/{quizId}
    @GetMapping("/quizzes/{quizId}")
    public Quiz getQuiz(@PathVariable Long quizId) {
        return quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
    }
    @PostMapping
    public QuizResult submitQuiz(@RequestBody QuizResult quizResult) throws JsonProcessingException {
        Map<Long, Long> answersMap = new ObjectMapper().readValue(
                quizResult.getAnswers(), new TypeReference<Map<Long, Long>>() {}
        );

        int score = 0;
        for (Map.Entry<Long, Long> entry : answersMap.entrySet()) {
            Long selectedOptionId = entry.getValue();
            AnswerOption option = answerOptionRepository.findById(selectedOptionId).orElse(null);
            if (option != null && option.isCorrect()) score++;
        }

        quizResult.setScore(score);
        return quizResultRepository.save(quizResult);
    }

}
