package tests;

import api.clients.UserClient;
import api.models.Credentials;
import io.qameta.allure.*;
import io.qameta.allure.junit5.AllureJunit5;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import pageobject.MainPage;
import utils.TestData;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Регистрация")
@ExtendWith(AllureJunit5.class)
public class RegistrationTest extends BaseTest {

    private String email;
    private String password;
    private String name;
    private String token;

    @BeforeEach
    void setUpUser() {
        email = TestData.randomEmail();
        password = TestData.randomPassword();
        name = TestData.randomName();
        token = null;
    }

    @AfterEach
    void cleanUp() {
        if (token != null && !token.isEmpty()) {
            new UserClient().deleteUser(token);
        }
    }

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Проверяем, что новый пользователь может зарегистрироваться через форму регистрации")
    @Severity(SeverityLevel.CRITICAL)
    void successfulRegistration() {
        new MainPage(driver)
                .open()
                .clickLoginAccount()
                .goToRegisterFromLogin()
                .fillForm(name, email, password)
                .submitExpectSuccess();

        // логинимся через API, чтобы взять токен и удалить юзера
        Response loginResponse = new UserClient().login(new Credentials(email, password));
        token = loginResponse.jsonPath().getString("accessToken");

        assertTrue(new MainPage(driver).hasText("Личный Кабинет"),
                "Ожидали, что регистрация пройдёт успешно");
    }

    @Test
    @DisplayName("Ошибка при коротком пароле")
    @Description("Минимальный пароль — 6 символов. Проверяем валидацию")
    @Severity(SeverityLevel.NORMAL)
    void registrationWithShortPassword() {
        boolean hasError = new MainPage(driver)
                .open()
                .clickLoginAccount()
                .goToRegisterFromLogin()
                .fillForm(name, email, TestData.shortPassword())
                .submitExpectError()
                .hasShortPasswordError();

        assertTrue(hasError, "Не показалась ошибка про некорректный пароль");
    }
}
