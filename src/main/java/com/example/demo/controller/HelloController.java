package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/")
    public String index() {
        return "Spring Boot 项目启动成功！";
    }

    @GetMapping("/api/hello")
    public Map<String, Object> hello(@RequestParam(defaultValue = "同学") String name) {
        return Map.of(
                "message", "Hello, " + name + "!",
                "time", LocalDateTime.now().toString()
        );
    }
}
