package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 学生管理接口（内存存储，重启后数据重置）
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final List<Student> students = new CopyOnWriteArrayList<>();
    private final AtomicLong nextId = new AtomicLong(0);

    public StudentController() {
        create(new Student(null, "张三", 18, 92.5));
        create(new Student(null, "李四", 19, 85.0));
    }

    @GetMapping
    public List<Student> list() {
        return students;
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        validate(student);
        student.setId(nextId.incrementAndGet());
        students.add(student);
        return student;
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student student) {
        Student existing = find(id);
        validate(student);
        student.setId(id);
        students.set(students.indexOf(existing), student);
        return student;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        students.remove(find(id));
    }

    private Student find(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "学生不存在"));
    }

    private void validate(Student student) {
        if (student.getName() == null || student.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "姓名不能为空");
        }
        if (student.getAge() == null || student.getAge() < 1 || student.getAge() > 150) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "年龄必须在 1-150 之间");
        }
        if (student.getScore() == null || student.getScore() < 0 || student.getScore() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "成绩必须在 0-100 之间");
        }
    }

    public static class Student {

        private Long id;
        private String name;
        private Integer age;
        private Double score;

        public Student() {
        }

        public Student(Long id, String name, Integer age, Double score) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.score = score;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getAge() {
            return age;
        }

        public void setAge(Integer age) {
            this.age = age;
        }

        public Double getScore() {
            return score;
        }

        public void setScore(Double score) {
            this.score = score;
        }
    }
}
