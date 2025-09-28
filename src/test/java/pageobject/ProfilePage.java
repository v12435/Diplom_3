package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {

    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By profileHeader = By.xpath("//a[text()='Личный Кабинет']");

    // перекрывающий оверлей модалки
    private final By modalOverlay = By.cssSelector("div.Modal_modal_overlay__x2ZCr");

    // признаки, что вышли из аккаунта
    private final By loginButtonOnMain = By.xpath("//button[text()='Войти в аккаунт']");
    private final By loginFormHeader = By.xpath("//h2[normalize-space()='Вход']");
    private final By loginFormSubmit = By.xpath("//button[normalize-space()='Войти']");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверяем, что личный кабинет открыт")
    public boolean isOpened() {
        return pageHasText("Личный Кабинет") || isVisible(profileHeader);
    }

    @Step("Выход из аккаунта")
    public LoginPage logout() {
        waitOverlayGoneSoft();

        WebElement btn = waitVisible(logoutButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);

        try {
            new Actions(driver).moveToElement(btn).pause(100).click().perform();
        } catch (RuntimeException e) {
            // попробуем закрыть перекрытие и кликнуть JS-ом
            try { new Actions(driver).sendKeys(Keys.ESCAPE).perform(); } catch (Exception ignored) {}
            waitOverlayGoneSoft();
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }

        // ждём, что вышли: либо кнопка "Войти в аккаунт" на главной, либо страница логина
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(loginButtonOnMain),
                    ExpectedConditions.visibilityOfElementLocated(loginFormHeader),
                    ExpectedConditions.visibilityOfElementLocated(loginFormSubmit)
            ));
            try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        } catch (TimeoutException ignored) {
        }

        return new LoginPage(driver);
    }

    private void waitOverlayGoneSoft() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(modalOverlay));
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
        } catch (TimeoutException ignored) {
        }
    }

    private boolean isVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
