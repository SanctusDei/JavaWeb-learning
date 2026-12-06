package com.sanctusdei.mapper;

import com.sanctusdei.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper // 应用程序在运行时候，会自动创建一个实现类对象(代理对象), 并且会自动将该实现类对象存入IOC容器
public interface UserMapper {

    @Select("select * from user")
    public List<User> findAll();

}
