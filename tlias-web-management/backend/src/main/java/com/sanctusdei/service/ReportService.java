package com.sanctusdei.service;

import com.sanctusdei.pojo.vo.JobOptionVO;
import com.sanctusdei.pojo.vo.StudentOptionVO;

import java.util.List;
import java.util.Map;

public interface ReportService {

    /// 统计各职位员工数量
    /// @return
    JobOptionVO getEmpJobData();

    /// 统计员工性别信息
    /// @return
    List<Map<String, Object>> getEmpGenderData();


    List<Map<String, Object>> getStudentDegreeData();

    StudentOptionVO getStudentClazzData();
}
