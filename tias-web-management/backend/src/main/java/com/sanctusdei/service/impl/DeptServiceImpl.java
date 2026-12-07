package com.sanctusdei.service.impl;

import com.sanctusdei.mapper.DeptMapper;
import com.sanctusdei.pojo.Dept;
import com.sanctusdei.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    @Override
    public List<Dept> findAll(){

       return deptMapper.findAll();

    }


}
