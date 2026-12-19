package com.example.demo.service;

import com.example.demo.Mapper.StudentMapper;
import com.example.demo.entity.Student;
import org.springframework.stereotype.Service;
@Service
public class StudentService {
    private final StudentMapper studentMapper;

    public StudentService(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }


    //补充：IlleaglArgumentException是非法参数异常，正常来说可用于自定义判断传入方法的参数不符合业务规则、参数非法时抛出
    //isBlank VS isEmpty isEmpty判断该字符串是否长度为0，而isBlank判断该字符串是否为空。
    public int add(Student s){
        if (s.getName()==null||s.getName().isBlank()){
            throw new IllegalArgumentException("姓名不能空");
        }
        if (s.getAge()==null||s.getAge()<1||s.getAge()>100){
            throw new IllegalArgumentException("年龄必须在1~100之间");
        }
        if (s.getScore()==null||s.getScore()<0||s.getScore()>100){
            throw new IllegalArgumentException("分数要在0~100之间");
        }
        return studentMapper.insert(s);
    }
}
