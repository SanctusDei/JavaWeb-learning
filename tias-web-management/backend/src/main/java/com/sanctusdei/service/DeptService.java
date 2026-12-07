package com.sanctusdei.service;

import com.sanctusdei.pojo.Dept;

import java.util.List;

public interface DeptService {

    /*
    * 查询所有部门
    * */
    List<Dept> findAll();
}
