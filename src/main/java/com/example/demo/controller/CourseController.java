package com.example.demo.controller;

import com.example.demo.Mapper.CourseMapper;
import com.example.demo.entity.Course;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class CourseController {
    private final CourseMapper course;

    public CourseController(CourseMapper course) {
        this.course = course;
    }

    @GetMapping("/api/courses")
    public List<Course> find(){
        return course.findAll();
    }
    @PostMapping("/api/courses")
    public Map<String, Object> add(@RequestBody Course c) {
        return Map.of("rows", course.insert(c));
    }
}
