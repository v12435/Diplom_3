package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    private static final String BASE_URL = "https://stellarburgers.nomoreparties.site/";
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
    public LoginPage clickLoginAccount() {
        click(loginButton);
        return new LoginPage(driver);
    }

    @Step("Переход в личный кабинет")
    public LoginPage clickProfile() {
        click(profileButton);
        return new LoginPage(driver);
    }

    @Step("Переход в конструктор")
    public ConstructorPage clickConstructor() {
        click(constructorButton);
        return new ConstructorPage(driver);
    }

    @Step("Переход в конструктор через логотип")
    public ConstructorPage clickLogo() {
        click(logo);
        return new ConstructorPage(driver);
    }

    @Step("Проверяем наличие текста на странице: {text}")
    public boolean hasText(String text) {
        return pageHasText(text);
    }
}
