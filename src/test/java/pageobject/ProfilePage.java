package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProfilePage extends BasePage {

    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By profileHeader = By.xpath("//a[text()='Личный Кабинет']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверяем, что личный кабинет открыт")
    public boolean isOpened() {
        return pageHasText("Личный Кабинет") || isVisible(profileHeader);
    }

    @Step("Выход из аккаунта")
    public LoginPage logout() {
        click(logoutButton);
        return new LoginPage(driver); // возвращаем страницу логина
    }

    private boolean isVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
