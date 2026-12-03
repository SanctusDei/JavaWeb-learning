package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class UserService2Test {

    private UserService userService;

    @BeforeEach
    public  void setup() {
        userService = new UserService();
    }

    @Test
    @DisplayName("获取性别-null值")
    public void testGetGender1(){
        Assertions.assertThrows(IllegalArgumentException.class, ()->{
            userService.getGender(null);
        });
    }
    @Test
    @DisplayName("获取性别-长度超出")
    public void testGetGender2(){
        Assertions.assertThrows(IllegalArgumentException.class, ()->{
            userService.getGender("102020203023020323232323231412341");
        });
    }

    @Test
    @DisplayName("获取性别-长度不足")
    public void testGetGender3(){
        Assertions.assertThrows(IllegalArgumentException.class, ()->{
            userService.getGender("110");
        });
    }
    @Test
    @DisplayName("获取性别-空字符")
    public void testGetGender4(){
        Assertions.assertThrows(IllegalArgumentException.class, ()->{
            userService.getGender("");
        });
    }

    @Test
    @DisplayName("获取性别-正常男性")
    public void testGetGender5(){
        String gender = userService.getGender("320281200410063275");
        Assertions.assertEquals("男", gender);
        };

    @Test
    @DisplayName("获取性别-正常女性")
    public void testGetGender6(){
        String gender = userService.getGender("320281200410063280");
        Assertions.assertEquals("女", gender);
    }

    /**
     * 测试获取年龄 - 正常
     */
    @Test
    @DisplayName("获取年龄-正常身份证")
    public void testGetAge() {
        Integer age = userService.getAge("320281200410063275");
        Assertions.assertEquals(22, age);
    }

    /**
     * 测试获取年龄 - null值
     */
    @Test
    @DisplayName("获取年龄-null值")
    public void testGetAge2() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getAge(null);
        });
    }

    /**
     * 测试获取年龄 - 超长
     */
    @Test
    @DisplayName("获取年龄-超长年龄")
    public void testGetAge3() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getAge("3222231312312312312312312312312332134");
        });
    }

    /**
     * 测试获取年龄 - 长度不足
     */
    @Test
    @DisplayName("获取年龄-长度不足")
    public void testGetAge4() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getAge("322");
        });
    }

    /**
     * 测试获取年龄 - 身份证出生年份错误
     */
    @Test
    @DisplayName("获取年龄 - 身份证出生年份错误")
    public void testGetAge5() {

        Integer age = userService.getAge("320281202610063275");
        Assertions.assertEquals(0, age);
    }

}
