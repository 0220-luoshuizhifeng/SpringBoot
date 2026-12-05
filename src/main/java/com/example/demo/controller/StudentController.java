package com.example.demo.controller;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
public class StudentController {

    private final JdbcTemplate jdbcTemplate;

    public StudentController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/students")
    public List<Map<String, Object>> list(@RequestParam(required = false) String name) {
        System.out.println("name = " + name);
        if (name == null || name.isEmpty()) {
            return jdbcTemplate.queryForList("select id, name, age, score from student order by id");
        }
        return jdbcTemplate.queryForList("select id, name, age, score from student where name like ? order by id", "%" + name + "%");
    }

    @PostMapping("/students/add")
    public void add(@RequestParam String name,
                    @RequestParam String age,
                    @RequestParam String score,
                    HttpServletResponse resp) throws IOException {
        jdbcTemplate.update("insert into student(name, age, score) values (?, ?, ?)",
                name, Integer.parseInt(age), Double.parseDouble(score));
        resp.sendRedirect("/students");   // 302，浏览器自动 GET /students
    }
}