package com.example.demo.Mapper;

import com.example.demo.entity.Course;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface CourseMapper {
    @Select("select id,name,teacher,credit from course order by id")
    List<Course> findAll();

    @Insert("insert into course(name, teacher, credit) values(#{name}, #{teacher}, #{credit})")
    int insert(Course course);
}
