package com.example.demo.repository;

// src/main/java/com/example/demo/repository/AnswerOptionRepository.java


import com.example.demo.model.AnswerOption;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerOptionRepository extends JpaRepository<AnswerOption, Long> {
}
