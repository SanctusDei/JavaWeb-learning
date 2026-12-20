package com.sanctusdei.controller;

import com.sanctusdei.common.PageResult;
import com.sanctusdei.common.Result;
import com.sanctusdei.pojo.entity.Student;
import com.sanctusdei.pojo.dto.StudentQueryParam;
import com.sanctusdei.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/{id}")
    public Result getStudentById(@PathVariable Integer id) {

        log.info("根据ID查询学员信息");
        Student student =  studentService.getStudentById(id);
        return Result.success(student);

    }

    @PutMapping
    public Result update(@RequestBody Student student) {

        log.info("修改学员信息");
        studentService.update(student);
        return Result.success();

    }

    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids) {

        log.info("删除学员: {}", ids);

        studentService.delete(ids);

        return Result.success();

    }

    @PutMapping("/violation/{id}/{score}")
    public Result updateVilationScore(@PathVariable Integer id,
                                      @PathVariable Integer score) {
        studentService.updateViolationScore(id, score);
        return Result.success();
    }


}
