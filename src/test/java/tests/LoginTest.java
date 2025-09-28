package tests;

import api.clients.UserClient;
import api.models.Credentials;
import api.models.User;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pageobject.*;
import utils.TestData;
import io.restassured.response.Response;

import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.DisplayName.class)
@Epic("Stellar Burgers")
@Feature("Авторизация")
public class LoginTest extends BaseTest {

    private final UserClient userClient = new UserClient();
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

        // создаём пользователя через API
        Response response = userClient.register(new User(email, password, name));
        if (response.statusCode() == 200) {
            token = response.jsonPath().getString("accessToken");
        } else if (response.statusCode() == 409) { // вдруг коллизия
            token = userClient.login(new Credentials(email, password)).jsonPath().getString("accessToken");
        }
    }

    @AfterEach
    void cleanUp() {
        if (token != null && !token.isEmpty()) {
            userClient.deleteUser(token);
        }
    }

    @Test
    @DisplayName("1. Вход в ЛК через кнопку 'Войти в аккаунт' на главной")
    @Description("Main -> Войти в аккаунт -> логин")
    @Severity(SeverityLevel.CRITICAL)
    void loginFromMainButton() {
        new MainPage(driver)
                .open()
                .clickLoginAccount()
                .login(email, password);
        checkLoginSuccess();
    }

    @Test
    @DisplayName("2. Вход в ЛК через кнопку 'Личный Кабинет'")
    @Description("Main -> Личный Кабинет -> логин")
    @Severity(SeverityLevel.CRITICAL)
    void loginFromProfileButton() {
        new MainPage(driver)
                .open()
                .clickProfile()
                .login(email, password);
        checkLoginSuccess();
    }

    @Test
    @DisplayName("3. Вход в ЛК через кнопку в форме регистрации")
    @Description("Login -> Регистрация -> 'Войти' -> логин")
    @Severity(SeverityLevel.NORMAL)
    void loginFromRegisterFormLink() {
        new MainPage(driver)
                .open()
                .clickProfile()
                .goToRegisterFromLogin()
                .goToLoginFromRegister()
                .login(email, password);
        checkLoginSuccess();
    }

    @Test
    @DisplayName("4. Вход в ЛК через форму восстановления пароля (с email)")
    @Description("Main -> Личный Кабинет -> 'Восстановить пароль' -> email -> 'Восстановить' -> 'Вспомнили пароль? Войти' -> логин")
    @Severity(SeverityLevel.NORMAL)
    void loginFromForgotPasswordWithEmail() {
        new MainPage(driver)
                .open()
                .clickProfile()                // → LoginPage
                .goToForgotPassword()          // → ForgotPasswordPage
                .enterEmail(email)
                .submit()                      // → ResetPasswordPage
                .goToLogin()                   // → LoginPage
                .login(email, password);       // → Main/Profile

        checkLoginSuccess();
    }

    @Test
    @DisplayName("5. Вход через ссылку 'Войти' на forgot-password")
    @Description("Main -> Личный Кабинет -> 'Восстановить пароль' -> 'Вспомнили пароль? Войти' -> логин")
    @Severity(SeverityLevel.NORMAL)
    void loginFromForgotPasswordDirectLink() {
        new MainPage(driver)
                .open()
                .clickProfile()           // → LoginPage
                .goToForgotPassword()     // → ForgotPasswordPage
                .goToLoginDirectly()              // → LoginPage
                .login(email, password);

        checkLoginSuccess();
    }


    @Step("Проверяем, что пользователь успешно вошёл и видит 'Личный Кабинет'")
    private void checkLoginSuccess() {
        assertTrue(new ProfilePage(driver).isOpened(),
                "Ожидалось, что личный кабинет откроется после логина");
    }
}
