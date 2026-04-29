package com.example.demo.controller;

import com.example.demo.model.AnswerOption;
import com.example.demo.model.QuizResult;
import com.example.demo.repository.AnswerOptionRepository;
import com.example.demo.repository.QuizResultRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/quiz-results")
public class QuizResultController {

    private final QuizResultRepository quizResultRepository;
    private final AnswerOptionRepository answerOptionRepository;
    private final ObjectMapper objectMapper;

    public QuizResultController(QuizResultRepository quizResultRepository,
                                AnswerOptionRepository answerOptionRepository,
                                ObjectMapper objectMapper) {
        this.quizResultRepository = quizResultRepository;
        this.answerOptionRepository = answerOptionRepository;
        this.objectMapper = objectMapper;
    }

    @PostMapping
    public QuizResult submitQuiz(@RequestBody QuizResult quizResult) throws Exception {
        // Parse JSON answers into Map<questionId, selectedOptionId>
        Map<Long, Long> answersMap = objectMapper.readValue(
                quizResult.getAnswers(), new TypeReference<Map<Long, Long>>() {}
        );

        // Calculate score
        int score = 0;
        for (Map.Entry<Long, Long> entry : answersMap.entrySet()) {
            Long selectedOptionId = entry.getValue();
            AnswerOption option = answerOptionRepository.findById(selectedOptionId).orElse(null);
            if (option != null && option.isCorrect()) {
                score++;
            }
        }

        quizResult.setScore(score);
        return quizResultRepository.save(quizResult);
    }
}
