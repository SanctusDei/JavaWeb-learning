package com.sanctusdei.mapper;

import com.sanctusdei.pojo.Student;
import com.sanctusdei.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentMapper {

    Integer countByClazzId(Integer clazzId);

    List<Student> page(StudentQueryParam studentQueryParam);

    void add(Student student);
}
