package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    private final String BASE_URL = "https://stellarburgers.nomoreparties.site/";
    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By profileButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");
    private final By logo = By.className("AppHeader_header__logo__2D0X2");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открываем главную страницу")
    public MainPage open() {
        driver.get(BASE_URL);
        return this;
    }

    @Step("Переход на страницу логина через 'Войти в аккаунт'")
    public void clickLoginAccount() {
        click(loginButton);
    }

    @Step("Переход в личный кабинет")
    public void clickProfile() {
        click(profileButton);
    }

    @Step("Переход в конструктор")
    public void clickConstructor() {
        click(constructorButton);
    }

    @Step("Переход в конструктор через логотип")
    public void clickLogo() {
        click(logo);
    }

    @Step("Проверяем наличие текста на странице: {text}")
    public boolean hasText(String text) {
        return pageHasText(text);
    }
}
