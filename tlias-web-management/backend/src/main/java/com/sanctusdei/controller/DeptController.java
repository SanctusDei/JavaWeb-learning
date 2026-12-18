package com.sanctusdei.controller;
import com.sanctusdei.pojo.entity.Dept;
import com.sanctusdei.common.Result;
import com.sanctusdei.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result list() {
//        System.out.println("查询全部部门数据");
        log.info("查询全部部门数据");
        List<Dept> deptList =  deptService.findAll();
        return Result.success(deptList);
    }

    @DeleteMapping
    public Result delete(Integer id) {
//        System.out.println("根据ID删除部门, id = " + id);
        log.info("根据ID删除部门: {}", id);
        deptService.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result save(@RequestBody Dept dept) {
//        System.out.println("新增部门, dept=" + dept);
        log.info("新增部门:{}", dept);
        deptService.save(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
//        System.out.println("根据ID查询, id = " + id);
        log.info("根据ID查询: {}", id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    @PutMapping
    public Result update(@RequestBody Dept dept) {
//        System.out.println("修改部门: dept" + dept);
        log.info("修改部门: {}", dept);
        deptService.update(dept);
        return Result.success(dept);
    }

}
