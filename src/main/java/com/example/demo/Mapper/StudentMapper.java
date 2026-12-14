package com.example.demo.Mapper;

import com.example.demo.entity.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentMapper {
    @Select("select id,name,age,score from student " +
            "order by id")
    List<Student> findAll();
    @Select("select id, name, age, score from student where id = #{id}")
    Student findById(@Param("id") int id);

    @Insert("insert into student(name, age, score) values(#{name}, #{age}, #{score})")
    int insert(Student student);

    @Update("update student set name = #{name}, age = #{age}, score = #{score} where id = #{id}")
    int update(Student student);

    @Delete("delete from student where id = #{id}")
    int delete(@Param("id") int id);

}
