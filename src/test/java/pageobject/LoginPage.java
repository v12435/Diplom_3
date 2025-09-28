package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordField = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By loginButton = By.xpath("//button[normalize-space(text())='Войти']");
    private final By registerLink = By.xpath("//a[@href='/register' or normalize-space(text())='Зарегистрироваться']");
    private final By forgotPasswordLink = By.xpath("//a[@href='/forgot-password' or normalize-space(text())='Восстановить пароль']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Авторизация: email={email}, пароль={password}")
    public MainPage login(String email, String password) {
        type(emailField, email);
        type(passwordField, password);
        clickHard(loginButton);
        return new MainPage(driver);
    }

    @Step("Переход на форму регистрации со страницы логина")
    public RegisterPage goToRegisterFromLogin() {
        clickHard(registerLink);
        return new RegisterPage(driver);
    }

    @Step("Переход на страницу восстановления пароля со страницы логина")
    public ForgotPasswordPage goToForgotPassword() {
        clickHard(forgotPasswordLink);
        return new ForgotPasswordPage(driver);
    }

    @Step("Проверяем, что форма логина отображается")
    public boolean isLoginFormVisible() {
        return isElementPresent(emailField)
                && isElementPresent(passwordField)
                && isElementPresent(loginButton);
    }

    @Step("Дожидаемся, пока форма логина станет видимой")
    public void checkLoginPageVisible() {
        waitVisible(emailField);
    }
}
