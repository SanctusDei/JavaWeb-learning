package com.sanctusdei.controller;

import com.sanctusdei.pojo.vo.JobOptionVO;
import com.sanctusdei.common.Result;
import com.sanctusdei.pojo.vo.StudentOptionVO;
import com.sanctusdei.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.swing.*;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/empJobData")
    public Result getEmpJobData() {
        log.info("统计各职位的人员的数量");
        JobOptionVO jobOptionVO = reportService.getEmpJobData();
        return Result.success(jobOptionVO);
    }

    /// 统计不同性别员工数量
    /// @return
    @GetMapping("/empGenderData")
    public Result getEmpGenderData() {
        log.info("统计员工性别信息");
        List<Map<String, Object>> genderList = reportService.getEmpGenderData();
        return Result.success(genderList);
    }

    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData() {

        log.info("统计学员学历信息");
        List<Map<String, Object>>  degreeList = reportService.getStudentDegreeData();
        return Result.success(degreeList);

    }

    @GetMapping("/studentCountData")
    public Result getStudentCountData() {

        log.info("统计各课程的学员数量");
        StudentOptionVO studentOptionVO = reportService.getStudentClazzData();
        return Result.success(studentOptionVO);

    }

}
