import org.example.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.Validate;

public class UserServiceTest {

    @Test
    public void testGetAge() {

        UserService userService = new UserService();
        Integer age = userService.getAge(2004, 2026);
        System.out.println(age);

    }

    @Test
    public void testGetGender(){
        UserService userService = new UserService();
        String gender = userService.getGender("320281200410063275");
        System.out.println(gender);
    }

    @Test
    public void testGenderWithAssert() {
        UserService userService = new UserService();
        String gender = userService.getGender("320281200410063275");
        // 断言
        Assertions.assertEquals("男", gender);

    }

    @Test
    public void testGenderWithAssert2(){

        UserService userService = new UserService();
        // assert
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            userService.getGender(null);
        });

    }

    @BeforeAll
    public static void beforeAll() {
        System.out.println("before all");
    }
    // 参数化测试
    @DisplayName("测试用户性别")
    @ParameterizedTest
    @ValueSource(strings = {"320281200410063275","320281200410063273"})
    public void testGetGender2(String idCard) {
        UserService userService = new UserService();
        String gender = userService.getGender(idCard);
        // assert
        Assertions.assertEquals("男", gender);
    }
}
