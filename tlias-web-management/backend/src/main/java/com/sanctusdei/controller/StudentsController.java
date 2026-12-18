package com.sanctusdei.controller;

import com.sanctusdei.pojo.PageResult;
import com.sanctusdei.pojo.Result;
import com.sanctusdei.pojo.Student;
import com.sanctusdei.pojo.StudentQueryParam;
import com.sanctusdei.service.StudentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public Result add(@RequestBody Student student) {
        log.info("添加学员");
        studentService.add(student);
        return Result.success();
    }
}
