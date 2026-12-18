package com.sanctusdei.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sanctusdei.mapper.StudentMapper;
import com.sanctusdei.pojo.PageResult;
import com.sanctusdei.pojo.Student;
import com.sanctusdei.pojo.StudentQueryParam;
import com.sanctusdei.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    /**分页查询学员
     * @param studentQueryParam 查询参数
     * @return 查询结果
     */
    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {

        // 设置页码和每页数量
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());

        PageInfo<Student> pageInfo = new PageInfo<>(studentMapper.page(studentQueryParam));

        return new PageResult<>(
                pageInfo.getTotal(),
                pageInfo.getList()
            );

    }
}
