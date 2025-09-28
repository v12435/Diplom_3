package tests;

import api.clients.UserClient;
import api.models.Credentials;
import api.models.User;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.ProfilePage;
import utils.TestData;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Stellar Burgers")
@Feature("Выход из аккаунта")
@TestMethodOrder(MethodOrderer.DisplayName.class)
public class LogoutTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private String email;
    private String password;
    private String name;
    private String token;

    @BeforeEach
    void setUpUserAndLogin() {
        email = TestData.randomEmail();
        password = TestData.randomPassword();
        name = TestData.randomName();

        // создаём пользователя через API
        userClient.register(new User(email, password, name));

        // логинимся через UI
        new MainPage(driver)
                .open()
                .clickLoginAccount()
                .login(email, password);

        // получаем токен для последующего удаления
        token = userClient.login(new Credentials(email, password))
                .jsonPath()
                .getString("accessToken");

        assertTrue(new ProfilePage(driver).isOpened(),
                "Ожидалось, что личный кабинет откроется после логина");
    }

    @AfterEach
    void cleanUp() {
        if (token != null && !token.isEmpty()) {
            userClient.deleteUser(token);
        }
    }

    @Test
    @DisplayName("1. Выход из аккаунта через личный кабинет")
    @Description("Профиль -> Выход -> Форма логина")
    @Severity(SeverityLevel.CRITICAL)
    void logoutFromProfile() {
        LoginPage loginPage = new MainPage(driver)
                .clickProfileAsLoggedIn()
                .logout();

        assertTrue(loginPage.isLoginFormVisible(),
                "После выхода должна быть показана форма логина");
    }
}
