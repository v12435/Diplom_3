package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainPage extends BasePage {

    private static final String BASE_URL = "https://stellarburgers.nomoreparties.site/";

    // Хедер
    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By profileButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath("//p[contains(@class,'AppHeader_header__linkText') and text()='Конструктор']");
    private final By logo = By.className("AppHeader_header__logo__2D0X2");

    // Вкладки конструктора (div с вложенным span)
    private final By bunsTab = By.xpath("//div[span[normalize-space()='Булки']]");
    private final By saucesTab = By.xpath("//div[span[normalize-space()='Соусы']]");
    private final By fillingsTab = By.xpath("//div[span[normalize-space()='Начинки']]");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    // ===== Навигация =====

    @Step("Открываем главную страницу")
    public MainPage open() {
        driver.get(BASE_URL);
        return this;
    }

    @Step("Переход на страницу логина через 'Войти в аккаунт'")
    public LoginPage clickLoginAccount() {
        click(loginButton);
        return new LoginPage(driver);
    }

    @Step("Переход к форме логина через 'Личный Кабинет' (неавторизованный пользователь)")
    public LoginPage clickProfile() {
        click(profileButton);
        return new LoginPage(driver);
    }

    @Step("Переход в личный кабинет (авторизованный пользователь)")
    public ProfilePage clickProfileAsLoggedIn() {
        click(profileButton);
        return new ProfilePage(driver);
    }

    @Step("Переход в конструктор через меню 'Конструктор'")
    public MainPage clickConstructor() {
        click(constructorButton);
        return this;
    }

    @Step("Переход в конструктор через логотип")
    public MainPage clickLogo() {
        click(logo);
        return this;
    }

    // ===== Работа с вкладками =====

    /** Клик по div вкладки и ожидание заголовка секции */
    private void clickTab(By locator, String sectionName) {
        WebElement tab = waitVisible(locator);

        // скроллим к div
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", tab);

        try {
            new Actions(driver).moveToElement(tab).pause(100).click().perform();
        } catch (RuntimeException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);
        }

        // ждём, пока вкладка станет активной
        wait.until(ExpectedConditions.attributeContains(tab, "class", "tab_tab_type_current"));

        // ждём появление заголовка секции
        By sectionHeader = By.xpath("//h2[normalize-space()='" + sectionName + "']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(sectionHeader));

        // дополнительная задержка 2 секунды перед скрином
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ignored) {
        }
    }


    @Step("Открываем вкладку 'Соусы'")
    public MainPage clickSaucesTab() {
        clickTab(saucesTab, "Соусы");
        return this;
    }

    @Step("Открываем вкладку 'Начинки'")
    public MainPage clickFillingsTab() {
        clickTab(fillingsTab, "Начинки");
        return this;
    }

    @Step("Открываем вкладку 'Булки'")
    public MainPage clickBunsTab() {
        clickTab(bunsTab, "Булки");
        return this;
    }

    @Step("Проверяем, что активная вкладка конструктора: {expected}")
    public void checkConstructorSection(String expected) {
        By tabLocator = By.xpath("//div[span[normalize-space()='" + expected + "']]");
        WebElement tab = waitVisible(tabLocator);
        assertTrue(tab.getAttribute("class").contains("tab_tab_type_current"),
                "Ожидали активную вкладку '" + expected + "', но сейчас активна другая");
    }

    @Step("Проверяем наличие текста на странице: {text}")
    public boolean hasText(String text) {
        return pageHasText(text);
    }
}
