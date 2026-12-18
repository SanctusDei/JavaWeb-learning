package com.sanctusdei.service;

import com.sanctusdei.common.PageResult;
import com.sanctusdei.pojo.entity.Student;
import com.sanctusdei.pojo.dto.StudentQueryParam;

public interface StudentService {

    void add(Student student);

    PageResult<Student> page(StudentQueryParam studentQueryParam);

    Student getStudentById(Integer id);
}
