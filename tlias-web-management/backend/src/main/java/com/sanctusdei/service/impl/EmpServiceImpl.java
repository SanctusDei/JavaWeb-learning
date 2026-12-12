package com.sanctusdei.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sanctusdei.mapper.EmpMapper;
import com.sanctusdei.pojo.Emp;
import com.sanctusdei.pojo.EmpQueryParam;
import com.sanctusdei.pojo.PageResult;
import com.sanctusdei.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
        // 原始分页查询
//    @Override
//    public PageResult<Emp> page(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer pageSize){
//        Long total = empMapper.count();
//        Integer start = (page - 1) * pageSize;
//        List<Emp> empList = empMapper.list(start, pageSize);
//        return new PageResult<>(total, empList);
//    }

    /**
     * PageHelper分页查询
     * @param page 页码
     * @param pageSize 每页记录数量
     * 注意事项:
     *       1. 定义的SQL语句结尾不能加封号;
     *       2. PageHelper 仅仅能对紧跟在其后母的第一个查询语句进行分页处理
     * */

    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {

        //1. 设置分页参数(PageHelper)
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());

        //2. 执行查询
        List<Emp> empList = empMapper.list(empQueryParam);

        //3. 解析并封装结果
        Page<Emp> p = (Page<Emp>) empList;

        return new PageResult<>(p.getTotal(), p.getResult());

    }
}
