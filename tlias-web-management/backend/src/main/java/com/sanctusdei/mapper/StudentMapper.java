package com.sanctusdei.mapper;

import com.sanctusdei.pojo.entity.Student;
import com.sanctusdei.pojo.dto.StudentQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    Integer countByClazzId(Integer clazzId);

    List<Student> page(StudentQueryParam studentQueryParam);

    void add(Student student);

    Student getStudentById(Integer id);

    void updateById(Student student);

    void deleteByIds(List<Integer> ids);

    void updateViolationScore(Integer id, Integer score);

    List<Map<String, Object>> countStudentDegreeData();

    List<Map<String, Object>> countStudentClazzData();
}
