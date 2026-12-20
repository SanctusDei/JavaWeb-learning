package com.sanctusdei.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginInfo {

    private Integer id; // 员工id
    private String username; //员工用户名
    private String name; //员工姓名
    private String token; // 令牌

}
