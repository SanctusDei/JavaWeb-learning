package com.sanctusdei.mapper;

import com.sanctusdei.pojo.Emp;
import com.sanctusdei.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {


    void insertBatch(List<EmpExpr> empExprList);

}
