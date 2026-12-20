package com.sanctusdei.controller;

import com.sanctusdei.common.Result;
import com.sanctusdei.pojo.dto.LoginRequest;
import com.sanctusdei.pojo.entity.Emp;
import com.sanctusdei.pojo.entity.LoginInfo;
import com.sanctusdei.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private EmpService empService;

    @PostMapping
    public Result login(@RequestBody LoginRequest loginRequest) {

        log.info("用户登陆请求");
        LoginInfo loginInfo = empService.login(loginRequest);
        return Result.success(loginInfo);

    }


}
