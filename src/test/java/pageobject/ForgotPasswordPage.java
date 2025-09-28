package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {

    private static final String URL = "https://stellarburgers.nomoreparties.site/forgot-password";

    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By resetButton = By.xpath("//button[text()='Восстановить']");
    private final By loginLink = By.xpath("//a[@href='/login' and text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открываем страницу восстановления пароля")
    public ForgotPasswordPage open() {
        driver.get(URL);
        return this;
    }

    @Step("Вводим email для восстановления: {email}")
    public ForgotPasswordPage enterEmail(String email) {
        type(emailField, email);
        return this;
    }

    @Step("Нажимаем кнопку 'Восстановить'")
    public ResetPasswordPage submit() {
        click(resetButton);
        return new ResetPasswordPage(driver);
    }

    @Step("Переходим по ссылке 'Войти' со страницы восстановления пароля")
    public LoginPage goToLoginDirectly() {
        click(loginLink);
        return new LoginPage(driver);
    }
}
