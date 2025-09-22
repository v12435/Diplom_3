package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // реальные локаторы на форме логина
    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Авторизация: email={email}, пароль={password}")
    public void login(String email, String password) {
        type(emailField, email);
        type(passwordField, password);
        click(loginButton);
    }

    @Step("Переход на форму регистрации")
    public void goToRegisterFromLogin() {
        click(registerLink);
    }

    @Step("Проверяем, что форма логина открыта")
    public void checkLoginPageVisible() {
        waitVisible(emailField); // ждём поле Email
    }
}
