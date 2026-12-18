package com.sanctusdei.controller;

import com.sanctusdei.pojo.PageResult;
import com.sanctusdei.pojo.Result;
import com.sanctusdei.pojo.Student;
import com.sanctusdei.pojo.StudentQueryParam;
import com.sanctusdei.service.StudentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentsController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public Result page(StudentQueryParam studentQueryParam) {

        log.info("分页查询学员");

        PageResult<Student> pageResult = studentService.page(studentQueryParam);

        return Result.success(pageResult);
    }

}
