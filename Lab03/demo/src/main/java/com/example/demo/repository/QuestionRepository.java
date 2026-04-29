package com.example.demo.repository;

// src/main/java/com/example/demo/repository/QuestionRepository.java

import com.example.demo.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}
