package com.example.demo.model;


import jakarta.persistence.*;

import java.util.Map;
@Entity
@Table(name = "quiz_results")
public class QuizResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Long quizId;

    // Store answers as JSON string
    @Column(columnDefinition = "TEXT")
    private String answers;

    // New field for score
    private Integer score = 0;

    public QuizResult() {}

    public QuizResult(Long userId, Long quizId, String answers, Integer score) {
        this.userId = userId;
        this.quizId = quizId;
        this.answers = answers;
        this.score = score;
    }

    // Getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getQuizId() { return quizId; }
    public void setQuizId(Long quizId) { this.quizId = quizId; }

    public String getAnswers() { return answers; }
    public void setAnswers(String answers) { this.answers = answers; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
}
