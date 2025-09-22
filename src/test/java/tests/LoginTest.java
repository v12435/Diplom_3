package tests;

import api.clients.UserClient;
import api.models.Credentials;
import api.models.User;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.*;
import pageobject.*;

import java.util.UUID;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

@TestMethodOrder(MethodOrderer.DisplayName.class)
public class LoginTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private String email;
    private String password;
    private String tokenForCleanup;

    @BeforeEach
    void createUser() {
        email = "auto+" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
        password = "qwerty1";

        var response = userClient.register(new User(email, password, "Auto"));
        if (response.statusCode() == 200) {
            tokenForCleanup = response.path("accessToken");
        } else if (response.statusCode() == 409) { // вдруг коллизия
            tokenForCleanup = userClient.login(new Credentials(email, password)).path("accessToken");
        }
    }

    @AfterEach
    void cleanup() {
        if (tokenForCleanup != null) {
            userClient.deleteUser(tokenForCleanup).then().statusCode(anyOf(is(200), is(202)));
        }
    }

    @Test
    @DisplayName("1. Вход по кнопке 'Войти в аккаунт' на главной")
    @Description("Main -> Войти в аккаунт -> логин")
    @Severity(SeverityLevel.CRITICAL)
    void loginFromMainButton() {
        new MainPage(driver).open().clickLoginAccount();
        new LoginPage(driver).login(email, password);
        checkLoginSuccess();
    }

    @Test
    @DisplayName("2. Вход через кнопку 'Личный Кабинет'")
    @Description("Main -> Личный Кабинет -> логин")
    @Severity(SeverityLevel.CRITICAL)
    void loginFromProfileButton() {
        new MainPage(driver).open().clickProfile();
        new LoginPage(driver).login(email, password);
        checkLoginSuccess();
    }

    @Test
    @DisplayName("3. Вход через кнопку в форме регистрации")
    @Description("Login -> Регистрация -> 'Войти' -> логин")
    @Severity(SeverityLevel.NORMAL)
    void loginFromRegisterFormLink() {
        new MainPage(driver).open().clickProfile();
        new LoginPage(driver).goToRegisterFromLogin();
        new RegisterPage(driver).goToLoginFromRegister();
        new LoginPage(driver).login(email, password);
        checkLoginSuccess();
    }

    @Test
    @DisplayName("4. Вход через кнопку в форме восстановления пароля")
    @Description("Forgot password -> 'Войти' -> логин")
    @Severity(SeverityLevel.NORMAL)
    void loginFromForgotPasswordFormLink() {
        driver.get("https://stellarburgers.nomoreparties.site/forgot-password");
        new ForgotPasswordPage(driver).goToLogin();
        new LoginPage(driver).login(email, password);
        checkLoginSuccess();
    }

    @Step("Проверяем, что пользователь успешно вошёл и видит 'Личный Кабинет'")
    void checkLoginSuccess() {
        Assertions.assertTrue(new ProfilePage(driver).isOpened(),
                "Ожидалось, что личный кабинет откроется после логина");
    }
}
