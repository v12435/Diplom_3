package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResetPasswordPage extends BasePage {

    // более универсальный локатор: ищет ссылку с href='/login'
    private final By loginLink = By.xpath("//a[@href='/login']");

    public ResetPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Переход на форму логина со страницы сброса пароля")
    public LoginPage goToLogin() {
        click(loginLink);
        return new LoginPage(driver);
    }
}
