package com.sanctusdei.service;

import com.sanctusdei.pojo.JobOption;

public interface ReportService {

    /// 统计各职位员工数量
    /// @return
    JobOption getEmpJobData();
}
