package com.sanctusdei.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sanctusdei.exception.BusinessException;
import com.sanctusdei.mapper.ClazzMapper;
import com.sanctusdei.mapper.StudentMapper;
import com.sanctusdei.pojo.Clazz;
import com.sanctusdei.pojo.ClazzOptionVO;
import com.sanctusdei.pojo.ClazzQueryParam;
import com.sanctusdei.pojo.PageResult;
import com.sanctusdei.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.print.DocFlavor;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {

        // 设置分页参数
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());

        // 执行分页查询
        List<Clazz> clazzList = clazzMapper.page(clazzQueryParam);

        // 封装分页信息
        PageInfo<Clazz> pageInfo = new PageInfo<>(clazzList);

        return new PageResult<>(
                pageInfo.getTotal(),
                pageInfo.getList()
        );

    }

    @Override
    public void add(Clazz clazz) {

        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.add(clazz);
    }

    @Override
    public Clazz getClazzById(Integer id) {

        return clazzMapper.getClazzById(id);
    }

    @Override
    public void update(Clazz clazz) {
        //1. 根据ID修改员工基本信息
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateById(clazz);

    }

    @Override
    @Transactional(rollbackFor = {Exception.class})
    public void delete(Integer id) {

        // 1. 查询班级关联的学生数量
        Integer count = studentMapper.countByClazzId(id);

        // 2. 判断是否存在关联学生
        if (count > 0) {
            throw new BusinessException(
                    "对不起，该班级下有学生，不能直接删除"
            );
        }

        // 3. 删除班级信息
        clazzMapper.deleteById(id);
    }

    @Override
    public List<ClazzOptionVO> list() {
        return clazzMapper.list();
    }


}
