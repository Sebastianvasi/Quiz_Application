package com.example.demo.controller;
// src/main/java/com/example/demo/controller/CourseController.java

import com.example.demo.model.Courses;
import com.example.demo.repository.CourseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000") // React dev server
@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepository courseRepository;

    public CourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @GetMapping
    public List<Courses> getAllCourses() {
        return courseRepository.findAll();
    }
}
