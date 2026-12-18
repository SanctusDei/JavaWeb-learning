package com.sanctusdei.mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StudentMapper {

    Integer countByClazzId(Integer clazzId);


}
