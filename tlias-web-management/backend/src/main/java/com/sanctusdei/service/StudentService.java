package com.sanctusdei.service;

import com.sanctusdei.pojo.PageResult;
import com.sanctusdei.pojo.Student;
import com.sanctusdei.pojo.StudentQueryParam;

public interface StudentService {

    void add(Student student);

    PageResult<Student> page(StudentQueryParam studentQueryParam);

}
