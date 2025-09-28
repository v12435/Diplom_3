package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // локаторы на форме логина
    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");
    private final By resetPasswordLink = By.xpath("//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Авторизация: email={email}, пароль={password}")
    public MainPage login(String email, String password) {
        type(emailField, email);
        type(passwordField, password);
        click(loginButton);
        return new MainPage(driver); // после логина попадаем на главную
    }

    @Step("Переход на форму регистрации")
    public RegisterPage goToRegisterFromLogin() {
        click(registerLink);
        return new RegisterPage(driver);
    }

    @Step("Переход на форму восстановления пароля")
    public ResetPasswordPage goToResetPassword() {
        click(resetPasswordLink);
        return new ResetPasswordPage(driver);
    }

    @Step("Проверяем, что форма логина открыта")
    public void checkLoginPageVisible() {
        waitVisible(emailField);
    }
}
