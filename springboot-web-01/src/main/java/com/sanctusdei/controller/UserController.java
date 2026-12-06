package com.sanctusdei.controller;

import cn.hutool.core.io.IoUtil;
import com.sanctusdei.pojo.User;
import com.sanctusdei.service.Impl.UserServiceImpl;
import com.sanctusdei.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/*
* 它在底层相当于 @Controller + @ResponseBody 的组合：

@Controller：告诉 Spring Boot 这是一个“请求处理类”，让它能够接收浏览器或前端（如 Axios）发来的 HTTP 请求。

@ResponseBody：把方法的返回值直接作为响应数据发回去；如果返回的是 Java 对象或集合，Spring Boot 会自动将其序列化为 JSON 格式（而不是把返回值当成网页文件名去跳转页面）
*
* */
//@RestController
//public class UserController {
//
//    @RequestMapping("/list")
//    public List<User> list() throws Exception {
//        //1. 加载并读取user.txt文件, 获取用户数据
//        InputStream in = this.getClass().getClassLoader().getResourceAsStream("user.txt");
//        ArrayList<String> lines = IoUtil.readLines(in, StandardCharsets.UTF_8, new ArrayList<>());
//
//        //2. 解析用户信息，封装为User对象 -> list集合
//
//        //3. 返回数据(json 数据)
//        return lines.stream().map(line -> {
//            String[] parts = line.split(",");
//            Integer id = Integer.parseInt(parts[0]);
//            String username = parts[1];
//            String password = parts[2];
//            String name = parts[3];
//            Integer age = Integer.parseInt(parts[4]);
//            LocalDateTime updateTime = LocalDateTime.parse(parts[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
//            return new User(id, username, password, name, age, updateTime);
//        }).toList();
//
//    }
//}

@RestController("UserController")
public class UserController {

    @Qualifier("UserService2") // 方法二 Qualifier + AutoWired
    @Autowired
//    @Resource(name = "UserService2") 方法三 Resource
    private UserService userService;

    @RequestMapping("/list")
    public List<User> list() throws Exception {

        //1. 调用service, 获取数据
        List<User> userList = userService.findAll();

        //2. 返回数据(json)
        return userList;

    }
}
