package tests;

import api.clients.UserClient;
import api.models.Credentials;
import api.models.User;
import io.qameta.allure.Description;
import org.junit.jupiter.api.*;
import pageobject.LoginPage;
import pageobject.MainPage;
import pageobject.ProfilePage;

import java.util.UUID;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

public class LogoutTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private String email;
    private String pass;
    private String tokenForCleanup;

    @BeforeEach
    void loginUser() {
        email = "logout+" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
        pass = "qwerty1";
        userClient.register(new User(email, pass, "LogoutUser")).then().statusCode(anyOf(is(200), is(409)));

        new MainPage(driver).open().clickLoginAccount();
        new LoginPage(driver).login(email, pass);
        Assertions.assertTrue(new MainPage(driver).hasText("Личный Кабинет"));
    }

    @AfterEach
    void cleanup() {
        tokenForCleanup = userClient.login(new Credentials(email, pass)).path("accessToken");
        if (tokenForCleanup != null) {
            userClient.deleteUser(tokenForCleanup).then().statusCode(anyOf(is(200), is(202)));
        }
    }

    @Test
    @DisplayName("Выход из аккаунта")
    @Description("Профиль -> Выход -> ожидаем форму входа")
    void logoutFromProfile() {
        new MainPage(driver).clickProfile();
        new ProfilePage(driver).logout();
        Assertions.assertTrue(new MainPage(driver).hasText("Войти"),
                "После выхода должна быть форма логина ('Войти')");
    }
}
