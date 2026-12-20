package com.sanctusdei.mapper;

import com.sanctusdei.pojo.dto.LoginRequest;
import com.sanctusdei.pojo.entity.Emp;
import com.sanctusdei.pojo.vo.EmpOptionVO;
import com.sanctusdei.pojo.dto.EmpQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {

    // 原始分页查询实现
//    /**
//     * 查询总记录数
//     * */
//    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
//    Long count();
//
//    /**
//     * 分页查询
//     * */
//    @Select("select e.*, d.name as deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time desc limit #{start}, #{pageSize}")
//    List<Emp> list(Integer start, Integer pageSize);
//    @Select("select e.*, d.name as deptName from emp e left join dept d on e.dept_id = d.id " +
//            "where e.name like '%' + #{name} + '%' and e.gender = #{gender} and e.entry_date between #{start} and #{end} " +
//            "order by e.update_time desc ")

    /// 条件查询
    /// @param empQueryParam 查询参数
    /// @return 查询到的员工列表
    List<Emp> list(EmpQueryParam empQueryParam);

    /// 添加员工基本信息
    /// @param emp 员工基本信息
    void insert(Emp emp);

    /// 批量删除员工基本信息
    /// @param ids 要删除的员工的id
    void deleteByIds(List<Integer> ids);


    /// 批量删除员工的工作经历
    /// @param empIds 员工id
    void deleteByEmpIds(List<Integer> empIds);

    /// 根据员工id来获取员工信息
    /// @param id 员工id
    /// @return 员工信息
    Emp getById(Integer id);

    /// 根据员工id更新员工
    /// @param emp 新的员工信息
    void updateById(Emp emp);

    /// 统计各职位的员工人数
    ///
    /// @return 职位名称及对应员工人数的集合
    List<Map<String, Object>> countEmpJobData();

    /// 统计员工性别信息
    /// @return
    List<Map<String, Object>> countEmpGenderData();

    /// 查询所有员工
    ///
    /// @return
    List<EmpOptionVO> findAll();

    Emp getUsernameAndPassword(LoginRequest loginRequest);
}
