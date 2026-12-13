package com.sanctusdei.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sanctusdei.mapper.EmpExprMapper;
import com.sanctusdei.mapper.EmpMapper;
import com.sanctusdei.pojo.Emp;
import com.sanctusdei.pojo.EmpExpr;
import com.sanctusdei.pojo.EmpQueryParam;
import com.sanctusdei.pojo.PageResult;
import com.sanctusdei.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

        // 原始分页查询
//    @Override
//    public PageResult<Emp> page(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer pageSize){
//        Long total = empMapper.count();
//        Integer start = (page - 1) * pageSize;
//        List<Emp> empList = empMapper.list(start, pageSize);
//        return new PageResult<>(total, empList);
//    }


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

    @Override
    public void save(Emp emp) {

        // 1. 保存员工基本信息
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);

        // 2. 保存员工工作经历信息
        List<EmpExpr> empExprList = emp.getExprList();

        if(!CollectionUtils.isEmpty(empExprList)) {
            // 遍历集合, 为empId赋值

            empExprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });

            empExprMapper.insertBatch(empExprList);

        }
    }
}
