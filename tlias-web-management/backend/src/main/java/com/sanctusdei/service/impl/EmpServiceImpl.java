package com.sanctusdei.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sanctusdei.common.PageResult;
import com.sanctusdei.mapper.EmpExprMapper;
import com.sanctusdei.mapper.EmpMapper;
import com.sanctusdei.pojo.dto.EmpQueryParam;
import com.sanctusdei.pojo.dto.LoginRequest;
import com.sanctusdei.pojo.entity.Emp;
import com.sanctusdei.pojo.entity.EmpExpr;
import com.sanctusdei.pojo.entity.EmpLog;
import com.sanctusdei.pojo.entity.LoginInfo;
import com.sanctusdei.pojo.vo.EmpOptionVO;
import com.sanctusdei.service.EmpLogService;
import com.sanctusdei.service.EmpService;
import com.sanctusdei.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.jdbc.Null;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpLogService empLogService;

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

    // 开启所有异常都会回滚
    @Transactional(rollbackFor = {Exception.class}) //事务管理 - 默认出现运行时异常RuntimeException才会回滚
    @Override
    public void save(Emp emp) {
        try {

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

        } finally {
            // 记录操作日志
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "新增员工信息" + emp);
            empLogService.insertLog(empLog);
        }
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {

        //1. 批量删除员工基本信息
        empMapper.deleteByIds(ids);

        //2. 删除员工的公共经历信息
        empMapper.deleteByEmpIds(ids);

    }

    /// 根据员工id来查询员工基本信息
    /// @param id 员工id
    /// @return 员工信息
    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getById(id);
    }

    /// 更新员工信息
    /// @param emp 更新的员工信息
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void update(Emp emp) {
        //1. 根据ID修改员工基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);

        //2. 根据ID修改员工的工作经历信息
        //2.1 先删除
        empMapper.deleteByEmpIds(List.of(emp.getId()));

        //2.2 再添加
        List<EmpExpr> exprList = emp.getExprList();

        if (!CollectionUtils.isEmpty(exprList)) {

            exprList.forEach(empExpr -> empExpr.setEmpId(emp.getId()));
            empExprMapper.insertBatch(exprList);

        }
    }

    @Override
    public List<EmpOptionVO> list() {
        return empMapper.findAll();
    }


    @Override
    public LoginInfo login(LoginRequest loginRequest) {
        Emp empLogin = empMapper.getUsernameAndPassword(loginRequest);
        if (empLogin == null) {
            return null;
        }

        Map<String, Object> claims = Map.of(
                "id", empLogin.getId(),
                "username", empLogin.getUsername()
        );

        String jwt = JwtUtils.generateJwt(claims);

        return new LoginInfo(
                empLogin.getId(),
                empLogin.getUsername(),
                empLogin.getName(),
                jwt
        );
    }


}
