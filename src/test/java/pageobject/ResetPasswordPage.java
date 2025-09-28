package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ResetPasswordPage extends BasePage {

    private final By loginLink = By.xpath("//a[@href='/login' and normalize-space(text())='Войти']");

    public ResetPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Переход на форму логина со страницы сброса пароля")
    public LoginPage goToLogin() {
        // ждём, пока URL изменится на reset-password
        wait.until(ExpectedConditions.urlContains("/reset-password"));

        // ждём, пока ссылка станет видимой и кликабельной (берём свежий элемент)
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(loginLink));
        link.click();

        // теперь мы реально должны оказаться на /login
        wait.until(ExpectedConditions.urlContains("/login"));

        return new LoginPage(driver);
    }
}
