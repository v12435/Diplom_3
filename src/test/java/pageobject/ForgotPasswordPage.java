package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {

    private static final String URL = "https://stellarburgers.nomoreparties.site/forgot-password";

    // локаторы
    private final By emailField = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By resetButton = By.xpath("//button[contains(text(),'Восстановить')]");
    private final By loginLink = By.xpath("//a[@href='/login']"); // "Вспомнили пароль? Войти"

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

    @Step("Кликаем по ссылке 'Войти' (Вспомнили пароль?) на странице восстановления")
    public LoginPage goToLoginDirectly() {
        click(loginLink);
        return new LoginPage(driver);
    }
}
