package tests;

import io.qameta.allure.*;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import pageobject.MainPage;
import pageobject.RegisterPage;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Регистрация")
@ExtendWith(AllureJunit5.class)
public class RegistrationTest extends BaseTest {

    private String email;
    private String password;
    private String name;

    @BeforeEach
    void setUpUser() {
        email = "auto+" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
        password = "qwerty1";
        name = "Автотест";
    }

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Проверяем, что новый пользователь может зарегистрироваться через форму регистрации")
    @Severity(SeverityLevel.CRITICAL)
    void successfulRegistration() {
        new MainPage(driver).open().clickLoginAccount();
        new RegisterPage(driver).register(name, email, password);

        assertTrue(new MainPage(driver).hasText("Личный Кабинет"),
                "Ожидали, что регистрация пройдёт успешно");
    }

    @Test
    @DisplayName("Ошибка при коротком пароле")
    @Description("Минимальный пароль — 6 символов. Проверяем валидацию")
    @Severity(SeverityLevel.NORMAL)
    void registrationWithShortPassword() {
        new MainPage(driver).open().clickLoginAccount();
        new RegisterPage(driver).register(name, email, "123");

        assertTrue(driver.getPageSource().contains("Некорректный пароль"),
                "Не показалась ошибка про некорректный пароль");
    }
}
