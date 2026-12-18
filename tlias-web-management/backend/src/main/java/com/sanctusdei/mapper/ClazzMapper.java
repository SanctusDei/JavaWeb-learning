package com.sanctusdei.mapper;

import com.sanctusdei.pojo.entity.Clazz;
import com.sanctusdei.pojo.vo.ClazzOptionVO;
import com.sanctusdei.pojo.dto.ClazzQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {

    /// 分页条件展示课程信息
    List<Clazz> page(ClazzQueryParam clazzQueryParam);

    void add(Clazz clazz);

    Clazz getClazzById(Integer id);

    void updateById(Clazz clazz);

    void deleteById(Integer id);

    List<ClazzOptionVO> list();
}
