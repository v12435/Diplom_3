package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    // поля формы
    private final By nameField = By.xpath("//fieldset[1]//input");
    private final By emailField = By.xpath("//fieldset[2]//input");
    private final By passwordField = By.xpath("//input[@type='password']");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLink = By.linkText("Войти");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Регистрируем пользователя: имя={name}, email={email}, пароль={password}")
    public void register(String name, String email, String password) {
        type(nameField, name);
        type(emailField, email);
        type(passwordField, password);
        click(registerButton);
    }

    @Step("Переход на форму логина из формы регистрации")
    public void goToLoginFromRegister() {
        click(loginLink);
    }

    @Step("Проверяем сообщение об ошибке 'Некорректный пароль'")
    public void checkShortPasswordError() {
        boolean hasError = pageHasText("Некорректный пароль");
        assert hasError : "Сообщение об ошибке не найдено";
    }
}
