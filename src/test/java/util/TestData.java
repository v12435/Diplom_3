package utils;

import java.util.UUID;

public class TestData {

    public static String randomEmail() {
        return "auto" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }

    // Валидный пароль: минимум 6 символов
    public static String randomPassword() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 6);
    }

    public static String randomName() {
        return "Авто_" + UUID.randomUUID().toString().substring(0, 5);
    }

    // Невалидный пароль: 5 символов (<6)
    public static String shortPassword() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 5);
    }
}
