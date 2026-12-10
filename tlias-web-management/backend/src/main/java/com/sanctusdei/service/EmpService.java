package com.sanctusdei.service;

import com.sanctusdei.pojo.Emp;
import com.sanctusdei.pojo.PageResult;


public interface EmpService {

    /**
     * 分页查询
     * @param page 页码
     * @param pageSize 每页记录数
     * @return 返回当前页的员工信息
     * */
    PageResult<Emp> page(Integer page, Integer pageSize);
}
