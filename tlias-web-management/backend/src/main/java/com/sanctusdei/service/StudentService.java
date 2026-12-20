package com.sanctusdei.service;

import com.sanctusdei.common.PageResult;
import com.sanctusdei.pojo.entity.Student;
import com.sanctusdei.pojo.dto.StudentQueryParam;

import java.util.List;

public interface StudentService {

    void add(Student student);

    PageResult<Student> page(StudentQueryParam studentQueryParam);

    Student getStudentById(Integer id);

    void update(Student student);

    void delete(List<Integer> ids);

    void updateViolationScore(Integer id, Integer score);
}
