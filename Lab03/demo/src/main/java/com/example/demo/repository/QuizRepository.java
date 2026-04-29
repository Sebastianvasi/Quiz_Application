package com.example.demo.repository;

// src/main/java/com/example/demo/repository/QuizRepository.java

import com.example.demo.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByCourseId(Long courseId);
}

