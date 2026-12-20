package com.sanctusdei.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sanctusdei.mapper.StudentMapper;
import com.sanctusdei.common.PageResult;
import com.sanctusdei.pojo.entity.Student;
import com.sanctusdei.pojo.dto.StudentQueryParam;
import com.sanctusdei.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    /** 添加学员
     * @param student 学员信息
     */
    @Override
    public void add(Student student) {

        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.add(student);
    }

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

    @Override
    public Student getStudentById(Integer id) {

       return studentMapper.getStudentById(id);

    }

    @Override
    public void update(Student student) {

        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateById(student);

    }

    @Override
    public void delete(List<Integer> ids) {

        if (ids == null || ids.isEmpty()) {

            return;

        }

        studentMapper.deleteByIds(ids);

    }

    @Override
    public void updateViolationScore(Integer id, Integer score) {

        studentMapper.updateViolationScore(id, score);

    }

}
