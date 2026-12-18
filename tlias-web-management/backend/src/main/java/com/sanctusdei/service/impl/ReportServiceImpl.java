package com.sanctusdei.service.impl;

import com.sanctusdei.mapper.EmpMapper;
import com.sanctusdei.pojo.vo.JobOptionVO;
import com.sanctusdei.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;

    @Override
    public JobOptionVO getEmpJobData() {

        List<Map<String, Object>> list = empMapper.countEmpJobData();

        List<Object> jobList = list.stream()
                .map(item -> item.get("jobName"))
                .toList();

        List<Object> dataList = list.stream()
                .map(item -> item.get("num"))
                .toList();

        return new JobOptionVO(jobList, dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return  empMapper.countEmpGenderData();
    }

}
