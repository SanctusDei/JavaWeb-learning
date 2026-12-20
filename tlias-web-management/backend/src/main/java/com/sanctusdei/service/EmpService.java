package com.sanctusdei.service;

import com.sanctusdei.pojo.dto.LoginRequest;
import com.sanctusdei.pojo.entity.Emp;
import com.sanctusdei.pojo.entity.LoginInfo;
import com.sanctusdei.pojo.vo.EmpOptionVO;
import com.sanctusdei.pojo.dto.EmpQueryParam;
import com.sanctusdei.common.PageResult;

import java.util.List;


public interface EmpService {

    /**
     * 分页条件查询
     * @param page 页码
     * @param pageSize 每页记录数
     * @param name 查询姓名
     * @param gender 查询性别
     * @param begin 查询入职起始时间
     * @param end 查询入职截止时间
     * @return 返回当前页的员工信息
     * */

    PageResult<Emp> page(EmpQueryParam empQueryParam);
    /**
     * 新增员工
     * @param emp 员工基本信息
     * */
    void save(Emp emp);

    /// 删除员工
    /// @param ids
    void delete(List<Integer> ids);

    /// 根据id返回员工信息
    /// @param id 员工id
    /// @return 返回员工信息
    Emp getInfo(Integer id);

    /// 更新员工
    /// @param emp 更新的员工信息
    void update(Emp emp);

    List<EmpOptionVO> list();

    LoginInfo login(LoginRequest loginRequest);
}
