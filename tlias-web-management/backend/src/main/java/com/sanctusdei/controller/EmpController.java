package com.sanctusdei.controller;

import com.sanctusdei.pojo.Emp;
import com.sanctusdei.pojo.EmpQueryParam;
import com.sanctusdei.pojo.PageResult;
import com.sanctusdei.pojo.Result;
import com.sanctusdei.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

/*
* 员工管理
* */

@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {

        log.info("分页查询: {}", empQueryParam);

        PageResult<Emp> pageResults  = empService.page(empQueryParam);

        return Result.success(pageResults);

    }
}
