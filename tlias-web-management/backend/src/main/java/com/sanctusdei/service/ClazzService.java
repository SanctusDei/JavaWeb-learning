package com.sanctusdei.service;

import com.sanctusdei.pojo.entity.Clazz;
import com.sanctusdei.pojo.vo.ClazzOptionVO;
import com.sanctusdei.pojo.dto.ClazzQueryParam;
import com.sanctusdei.common.PageResult;

import java.util.List;

public interface ClazzService {

    /// 分页获取符合条件的课程信息
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    /// 添加课程
    void add(Clazz clazz);

    /// 根据ID获取课程信息
    Clazz getClazzById(Integer id);

    /// 修改课程信息
    void update(Clazz clazz);

    /// 删除课程
    void delete(Integer id);

    /// 查询所有课程
    List<ClazzOptionVO> list();

}
