package tests;

import api.clients.UserClient;
import api.models.Credentials;
import api.models.User;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pageobject.*;

import java.util.UUID;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

@Epic("Stellar Burgers")
@Feature("Личный кабинет")
@TestMethodOrder(MethodOrderer.DisplayName.class)
public class ProfileTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private String email;
    private String password;
    private String tokenForCleanup;

    @BeforeEach
    void createUser() {
        email = "auto+" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
        password = "Qwerty123";

        var response = userClient.register(new User(email, password, "Auto"));
        if (response.statusCode() == 200) {
            tokenForCleanup = response.path("accessToken");
        } else if (response.statusCode() == 409) {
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
    @DisplayName("1. Переход в личный кабинет")
    @Description("После логина пользователь может попасть в личный кабинет")
    @Severity(SeverityLevel.CRITICAL)
    void goToProfile() {
        new MainPage(driver).open().clickLoginAccount();
        new LoginPage(driver).login(email, password);

        Assertions.assertTrue(new ProfilePage(driver).isOpened(),
                "Ожидалось, что личный кабинет откроется");
    }

    @Test
    @DisplayName("2. Выход из аккаунта")
    @Description("После логина пользователь может выйти из аккаунта через личный кабинет")
    @Severity(SeverityLevel.CRITICAL)
    void logoutFromProfile() {
        new MainPage(driver).open().clickLoginAccount();
        new LoginPage(driver).login(email, password);

        ProfilePage profile = new ProfilePage(driver);
        Assertions.assertTrue(profile.isOpened(), "Личный кабинет не открылся");

        profile.logout();
        Assertions.assertTrue(new MainPage(driver).hasText("Войти в аккаунт"),
                "Ожидалось, что после выхода появится кнопка 'Войти в аккаунт'");
    }
}
