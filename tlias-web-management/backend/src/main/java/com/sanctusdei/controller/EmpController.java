package com.sanctusdei.controller;

import com.sanctusdei.common.PageResult;
import com.sanctusdei.common.Result;
import com.sanctusdei.pojo.dto.EmpQueryParam;
import com.sanctusdei.pojo.entity.Emp;
import com.sanctusdei.pojo.vo.EmpOptionVO;
import com.sanctusdei.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    /// 根据id来查询员工信息
    /// @param id 员工id
    /// @return Result.success
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {

        log.info("根据id来查询员工信息: {}", id);

        Emp empInfo = empService.getInfo(id);

        return Result.success(empInfo);
    }

    /// 新的员工信息
    /// @param emp 新的员工信息
    /// @return Result.success
    @PutMapping
    public Result update(@RequestBody Emp emp) {

        log.info("修改员工: {}", emp);
        empService.update(emp);
        return Result.success();

    }

    @GetMapping("/list")
    public Result list() {
        log.info("查询所有员工");
        List<EmpOptionVO> empList =  empService.list();
        return Result.success(empList);
    }

}
