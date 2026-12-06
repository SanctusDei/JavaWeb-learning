package com.sanctusdei;
import com.sanctusdei.mapper.UserMapper;
import com.sanctusdei.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest // SpringBoot单元测试的注解 - 当前测试类中的测试方法运行时，会启动springboot项目 -IOC
class SpringbootMybatisQuickstartApplicationTests {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void testFindAll() {
        List<User> userList = userMapper.findAll();
        userList.forEach(System.out::println);
    }

    @Test
    public void testDeleteById() {
        userMapper.deleteById(5);
    }

   /* @Test
    public void testInsert() {
        User user = new User(5, "zhouyu", "123444","周瑜", 23, LocalDateTime.now());
        userMapper.insert(user);
    }*/

    @Test
    public void testUpdate(){

        User user = new User(1, "libai", "123456", "李白", 24, LocalDateTime.now());
        userMapper.update(user);
    }

    @Test
    public void testfindByUsernameAndPassword(){

        User user = userMapper.findByUsernameAndPassword("libai", "123456");

        System.out.println(user);

    }

}
