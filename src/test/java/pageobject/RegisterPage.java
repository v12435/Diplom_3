package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private final By nameField = By.xpath("//fieldset[1]//input");
    private final By emailField = By.xpath("//fieldset[2]//input");
    private final By passwordField = By.xpath("//input[@type='password']");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLink = By.linkText("Войти");

    // сообщение об ошибке валидации пароля
    private final By passwordError = By.xpath(
            "//p[@class='input__error text_type_main-default' and text()='Некорректный пароль']"
    );

    // маркер успешного перехода на главную (кнопка «Личный Кабинет» в шапке)
    private final By profileButton = By.xpath("//p[text()='Личный Кабинет']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Заполняем форму регистрации: имя={name}, email={email}, пароль={password}")
    public RegisterPage fillForm(String name, String email, String password) {
        type(nameField, name);
        type(emailField, email);
        type(passwordField, password);
        return this;
    }

    @Step("Отправляем форму регистрации (успешный сценарий)")
    public MainPage submitExpectSuccess() {
        click(registerButton);
        // ждём, пока загрузится главная с авторизацией
        waitVisible(profileButton);
        return new MainPage(driver);
    }

    @Step("Отправляем форму регистрации (ожидаем ошибку)")
    public RegisterPage submitExpectError() {
        click(registerButton);
        // ждём появления текста «Некорректный пароль»
        waitVisible(passwordError);
        return this;
    }

    @Step("Переход на форму логина из формы регистрации")
    public LoginPage goToLoginFromRegister() {
        click(loginLink);
        return new LoginPage(driver);
    }

    @Step("Проверяем сообщение об ошибке 'Некорректный пароль'")
    public boolean hasShortPasswordError() {
        return isElementPresent(passwordError);
    }
}
