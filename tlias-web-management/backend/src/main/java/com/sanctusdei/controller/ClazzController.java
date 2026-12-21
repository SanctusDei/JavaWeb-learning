package com.sanctusdei.controller;

import com.sanctusdei.annotation.LogOperation;
import com.sanctusdei.common.PageResult;
import com.sanctusdei.common.Result;
import com.sanctusdei.pojo.dto.ClazzQueryParam;
import com.sanctusdei.pojo.entity.Clazz;
import com.sanctusdei.pojo.vo.ClazzOptionVO;
import com.sanctusdei.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    @GetMapping
    public Result page(ClazzQueryParam clazzQueryParam) {
        log.info("分页获取课程信息");
        PageResult<Clazz> pageResult =  clazzService.page(clazzQueryParam);
        return Result.success(pageResult);
    }

    @LogOperation
    @PostMapping
    public Result add(@RequestBody Clazz clazz) {

        log.info("添加课程: {}", clazz);
        clazzService.add(clazz);
        return Result.success();

    }

    @GetMapping("/{id}")
    public Result getClazzById(@PathVariable Integer id) {

        log.info("更具ID获取课程信息");
        Clazz clazz = clazzService.getClazzById(id);
        return Result.success(clazz);

    }

    @PutMapping
    public Result update(@RequestBody Clazz clazz) {
        log.info("修改课程信息");
        clazzService.update(clazz);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除课程");
        clazzService.delete(id);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list() {

        log.info("查询所有班级");

        List<ClazzOptionVO> clazzOptionVOList = clazzService.list();

        return Result.success(clazzOptionVOList);

    }
}
