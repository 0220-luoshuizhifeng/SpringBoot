package com.example.demo.controller;


import com.example.demo.entity.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.*;
//提示写的
@RestController
public class PracticeController {
    //提示写的
    private final JdbcTemplate jdbcTemplate;

    public PracticeController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/practise/students/{id}")//Pathvariable 是获取路径值，从Path就可以看出
    public Object getOne(@PathVariable int id){
        List<Map<String,Object>> list = jdbcTemplate.queryForList
                ("select id,name,age,score from student where id=?",id);
        if (list.isEmpty())return Map.of("error","没有这个学生");
        return list.get(0);
    }

    @PostMapping("/practise/students")//RequestBody才是从对象中请求数据，RequestParam是数据库数据，能直接拿到
    public Map<String,Object> create(@RequestBody Student s){
        //不记得里面的元素了
        int rows=jdbcTemplate.update("insert into student(name,age,score) values (?,?,?)",s.getName(),s.getAge(),s.getScore());
        return Map.of("rows",rows);
    }




}
