package com.sanctusdei.service;

import com.sanctusdei.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {

    /// 统计各职位员工数量
    /// @return
    JobOption getEmpJobData();

    /// 统计员工性别信息
    /// @return
    List<Map<String, Object>> getEmpGenderData();
}
