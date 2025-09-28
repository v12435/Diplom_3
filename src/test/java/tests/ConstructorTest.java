package tests;

import api.clients.UserClient;
import api.models.Credentials;
import api.models.User;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import pageobject.MainPage;
import utils.TestData;

import static io.qameta.allure.Allure.step;

@Epic("Stellar Burgers")
@Feature("Конструктор бургеров")
public class ConstructorTest extends BaseTest {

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
            token = userClient.login(new Credentials(email, password))
                    .jsonPath()
                    .getString("accessToken");
        }
    }

    @AfterEach
    void cleanUp() {
        if (token != null && !token.isEmpty()) {
            userClient.deleteUser(token);
        }
    }

    @Test
    @DisplayName("1. Переключение на вкладку 'Соусы'")
    @Description("После клика на вкладку 'Соусы' она становится активной")
    @Severity(SeverityLevel.NORMAL)
    void saucesTabOpens() {
        MainPage main = new MainPage(driver).open();
        step("Кликаем по вкладке 'Соусы'", main::clickSaucesTab);
        step("Проверяем, что активна вкладка 'Соусы'", () -> main.checkConstructorSection("Соусы"));
    }

    @Test
    @DisplayName("2. Переключение на вкладку 'Начинки'")
    @Description("После клика на вкладку 'Начинки' она становится активной")
    @Severity(SeverityLevel.NORMAL)
    void fillingsTabOpens() {
        MainPage main = new MainPage(driver).open();
        step("Кликаем по вкладке 'Начинки'", main::clickFillingsTab);
        step("Проверяем, что активна вкладка 'Начинки'", () -> main.checkConstructorSection("Начинки"));
    }

    @Test
    @DisplayName("3. Переключение на вкладку 'Булки'")
    @Description("После клика на вкладку 'Булки' она становится активной")
    @Severity(SeverityLevel.NORMAL)
    void bunsTabOpens() {
        MainPage main = new MainPage(driver).open();
        step("Кликаем по вкладке 'Булки'", main::clickBunsTab);
        step("Проверяем, что активна вкладка 'Булки'", () -> main.checkConstructorSection("Булки"));
    }

    @Test
    @DisplayName("4. Авторизованный: переход в конструктор через кнопку меню")
    @Description("Авторизованный пользователь жмёт 'Конструктор' и видит вкладку 'Булки'")
    @Severity(SeverityLevel.CRITICAL)
    void goToConstructorFromMenu_Authorized() {
        MainPage main = new MainPage(driver)
                .open()
                .clickLoginAccount()
                .login(email, password); // логин

        step("Кликаем по кнопке 'Конструктор'", main::clickConstructor);
        step("Проверяем, что активна вкладка 'Булки'", () -> main.checkConstructorSection("Булки"));
    }

    @Test
    @DisplayName("5. Авторизованный: переход в конструктор через логотип")
    @Description("Авторизованный пользователь жмёт на логотип и видит вкладку 'Булки'")
    @Severity(SeverityLevel.CRITICAL)
    void goToConstructorFromLogo_Authorized() {
        MainPage main = new MainPage(driver)
                .open()
                .clickLoginAccount()
                .login(email, password); // логин

        step("Кликаем по логотипу", main::clickLogo);
        step("Проверяем, что активна вкладка 'Булки'", () -> main.checkConstructorSection("Булки"));
    }
}
