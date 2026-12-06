package com.sanctusdei.service.Impl;

import com.sanctusdei.controller.UserController;
import com.sanctusdei.dao.UserDao;
import com.sanctusdei.dao.impl.UserDaoImpl;
import com.sanctusdei.pojo.User;
import com.sanctusdei.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Service("UserService")
public class UserServiceImpl implements UserService {

    // 方法一: 属性注入
    @Autowired //应用程序运行时，会自动的查询该类型的bean对象，并赋值给该成员变量
    private UserDao userDao;

    // 方式二: 构造器注入
//    private final UserDao userDao;
//    @Autowired
//    public UserController(UserService userService) {
//        this.userDao = UserDao;
//    }

    // 方式三: setter注入
//    private UserDao userDao;
//    @Autowired
//    public void setUserDao(UserDao userDao) {
//        this.userDao = UserDao;
//    }

    @Override
    public List<User> findAll() {

        //1. 调用dao, 获取数据
        List<String> lines = userDao.findAll();

        //2. 解析用户信息，封装为User对象 -> list合集
        List<User> userList = lines.stream().map(line -> {
            String[] parts = line.split(",");
            Integer id = Integer.parseInt(parts[0]);
            String username = parts[1];
            String password = parts[2];
            String name = parts[3];
            Integer age = Integer.parseInt(parts[4]);
            LocalDateTime updateTime = LocalDateTime.parse(parts[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mmf:ss"));
            return new User(id, username, password, name, age, updateTime);
        }).toList();

        return userList;
    }
}
