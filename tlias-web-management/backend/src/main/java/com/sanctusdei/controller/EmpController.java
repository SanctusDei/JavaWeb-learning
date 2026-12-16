package com.sanctusdei.controller;

import com.sanctusdei.pojo.Emp;
import com.sanctusdei.pojo.EmpQueryParam;
import com.sanctusdei.pojo.PageResult;
import com.sanctusdei.pojo.Result;
import com.sanctusdei.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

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

    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("新增员工: {}", emp);
        empService.save(emp);
        return Result.success();
    }

    /// 删除员工
    /// @param ids 删除员工的id
    /// @return Result
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {

           log.info("删除员工: {}", ids);

           empService.delete(ids);

           return Result.success();

    }

}
