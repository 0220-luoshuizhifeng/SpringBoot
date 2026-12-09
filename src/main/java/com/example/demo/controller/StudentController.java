package com.example.demo.controller;

import com.example.demo.entity.Student;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
/*

 ============ 旧页面（Servlet 时代的地址，保留兼容） ============

*/

    @GetMapping("/students")
    public List<Map<String, Object>> listLegacy(@RequestParam(required = false) String name) {
        if (name == null || name.isEmpty()) {
            return jdbcTemplate.queryForList("select id, name, age, score from student order by id");
        }
        return jdbcTemplate.queryForList(
                "select id, name, age, score from student where name like ? order by id", "%" + name + "%");
    }

    @PostMapping("/students/add")
    public void addLegacy(@RequestParam String name, @RequestParam String age, @RequestParam String score,
                          HttpServletResponse resp) throws IOException {
        jdbcTemplate.update("insert into student(name, age, score) values (?, ?, ?)",
                name, Integer.parseInt(age), Double.parseDouble(score));
        resp.sendRedirect("/students");
    }
/*

 ============ REST API（前端 index.html 用这套） ============

*/

    @GetMapping("/api/students")
    public List<Map<String, Object>> list(@RequestParam(required = false) String name) {
        if (name == null || name.isEmpty()) {
            return jdbcTemplate.queryForList("select id, name, age, score from student order by id");
        }
        return jdbcTemplate.queryForList(
                "select id, name, age, score from student where name like ? order by id", "%" + name + "%");
    }

    @GetMapping("/api/students/{id}")//查询
    public Object getOne(@PathVariable int id) {
        List<Map<String, Object>> list = jdbcTemplate.queryForList(
                "select id, name, age, score from student where id = ?", id);
        if (list.isEmpty()) {
            return Map.of("error", "没有这个学生");
        }
        return list.get(0);
    }

    @PostMapping("/api/students")//添加
    public Map<String, Object> create(@RequestBody Student s) {
        int rows = jdbcTemplate.update("insert into student(name, age, score) values (?, ?, ?)",
                s.getName(), s.getAge(), s.getScore());
        return Map.of("rows", rows, "added", s.getName() == null ? "" : s.getName());
    }

    @PutMapping("/api/students/{id}")//更新
    public Map<String, Object> update(@PathVariable int id, @RequestBody Student s) {
        int rows = jdbcTemplate.update("update student set name = ?, age = ?, score = ? where id = ?",
                s.getName(), s.getAge(), s.getScore(), id);
        return Map.of("rows", rows);
    }

    @DeleteMapping("/api/students/{id}")
    public Map<String, Object> delete(@PathVariable int id) {
        int rows = jdbcTemplate.update("delete from student where id = ?", id);
        return Map.of("rows", rows);
    }
}
