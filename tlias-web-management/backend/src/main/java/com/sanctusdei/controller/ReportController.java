package com.sanctusdei.controller;

import com.sanctusdei.pojo.JobOption;
import com.sanctusdei.pojo.Result;
import com.sanctusdei.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/empJobData")
    public Result getEmpJobData() {
        log.info("统计各职位的人员的数量");
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }


}
