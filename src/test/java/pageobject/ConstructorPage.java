package pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConstructorPage extends BasePage {

    private final By bunsTab = By.xpath("//span[text()='Булки']");
    private final By saucesTab = By.xpath("//span[text()='Соусы']");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']");
    private final By activeTab = By.xpath("//div[contains(@class,'tab_tab_type_current')]/span");

    public ConstructorPage(WebDriver driver) {
        super(driver);
    }

    @Step("Клик по вкладке 'Булки'")
    public void clickBuns() {
        click(bunsTab);
    }

    @Step("Клик по вкладке 'Соусы'")
    public void clickSauces() {
        click(saucesTab);
    }

    @Step("Клик по вкладке 'Начинки'")
    public void clickFillings() {
        click(fillingsTab);
    }

    @Step("Проверяем, что активная вкладка: {expected}")
    public void checkHeader(String expected) {
        String text = waitVisible(activeTab).getText();
        assertTrue(text.contains(expected),
                "Ожидали '" + expected + "', но получили '" + text + "'");
    }
}
