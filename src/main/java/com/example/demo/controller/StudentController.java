package com.example.demo.controller;

import com.example.demo.Mapper.StudentMapper;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class StudentController {

    private final JdbcTemplate jdbcTemplate;
    private final StudentMapper studentMapper;

    public StudentController(JdbcTemplate jdbcTemplate, StudentMapper studentMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.studentMapper=studentMapper;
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

    @GetMapping("/api/students")
    public List<Map<String,Object>> list(
            @RequestParam(required=false) String name,
            @RequestParam(required=false) Integer minScore,
            @RequestParam(required=false) Integer maxScore){//得到了姓名、最小成绩和最大成绩
        //目标：按照分数段进行筛选
        StringBuilder sql=new StringBuilder("select name,id,age,score from student where 1=1");//此时就已经能筛选分数85<=score<=95
        //因为List我们要query获取list ok大概就这样
        List<Object> args=new ArrayList<>();
        if (name!=null&&!name.isEmpty()){
            sql.append(" and name like ?");
            args.add("%"+name+"%");
        }
        if(minScore!=null){
            sql.append(" and score>?");
            args.add(minScore);
        }
        if(maxScore!=null){
            sql.append(" and score<?");
            args.add(maxScore);
        }
        return jdbcTemplate.queryForList(sql.toString(),args.toArray());
    }
    @GetMapping("api/students/mybatis")
    public List<Student> listMybatis(){
        return studentMapper.findAll();

    }
    @GetMapping("/api/students/mybatis/{id}")
    public Object getMybatis(@PathVariable int id) {
        Student s = studentMapper.findById(id);
        if (s == null) return Map.of("error", "没有这个学生");
        return s;
    }

    @PostMapping("/api/students/mybatis")
    public Map<String, Object> addMybatis(@RequestBody Student s) {
        return Map.of("rows", studentMapper.insert(s));
    }

    @PutMapping("/api/students/mybatis/{id}")
    public Map<String, Object> updateMybatis(@PathVariable int id, @RequestBody Student s) {
        s.setId(id);
        return Map.of("rows", studentMapper.update(s));
    }

    @DeleteMapping("/api/students/mybatis/{id}")
    public Map<String, Object> delMybatis(@PathVariable int id) {
        return Map.of("rows", studentMapper.delete(id));
    }
}
