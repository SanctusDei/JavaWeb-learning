package org.example;

public class UserService {

    public boolean login(String username, String password) {
        return "admin".equals(username)
                && "123456".equals(password);
    }

    public int getAge(int birthYear, int currentYear) {
        if (birthYear > currentYear) {
            throw new IllegalArgumentException("出生年份不合法");
        }

        return currentYear - birthYear;
    }

    public String getGender(String idCard) {
        if (idCard == null || idCard.length() != 18) {
            throw new IllegalArgumentException("无效的身份证");
        }

        return Integer.parseInt(idCard.substring(16, 17)) % 2 == 1 ? "男" : "女";

    }
}
