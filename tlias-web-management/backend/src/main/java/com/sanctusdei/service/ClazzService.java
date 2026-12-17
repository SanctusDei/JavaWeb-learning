package com.sanctusdei.service;

import com.sanctusdei.pojo.Clazz;
import com.sanctusdei.pojo.ClazzQueryParam;
import com.sanctusdei.pojo.PageResult;

public interface ClazzService {

    /// 分页获取符合条件的课程信息
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    void add(Clazz clazz);
}
