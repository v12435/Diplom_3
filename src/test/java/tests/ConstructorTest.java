package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pageobject.ConstructorPage;
import pageobject.MainPage;

import static io.qameta.allure.Allure.step;

@Epic("Stellar Burgers")
@Feature("Конструктор бургеров")
public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переходы между вкладками: Булки, Соусы, Начинки")
    @Description("Проверяем, что в конструкторе работают вкладки")
    @Severity(SeverityLevel.NORMAL)
    void constructorTabs() {
        step("Открываем главную страницу", () -> new MainPage(driver).open());

        step("Переходим во вкладку 'Соусы'", () -> {
            ConstructorPage constructor = new ConstructorPage(driver);
            constructor.clickSauces();
            constructor.checkHeader("Соусы");
        });

        step("Переходим во вкладку 'Начинки'", () -> {
            ConstructorPage constructor = new ConstructorPage(driver);
            constructor.clickFillings();
            constructor.checkHeader("Начинки");
        });

        step("Переходим во вкладку 'Булки'", () -> {
            ConstructorPage constructor = new ConstructorPage(driver);
            constructor.clickBuns();
            constructor.checkHeader("Булки");
        });
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    @Description("Проверяем, что кнопка и логотип возвращают в конструктор")
    @Severity(SeverityLevel.CRITICAL)
    void goFromProfileToConstructor() {
        step("Открываем главную страницу", () -> new MainPage(driver).open());

        step("Переходим в конструктор через меню", () -> {
            new MainPage(driver).clickConstructor();
            new ConstructorPage(driver).checkHeader("Булки");
        });

        step("Переходим в конструктор через логотип", () -> {
            new MainPage(driver).clickLogo();
            new ConstructorPage(driver).checkHeader("Булки");
        });
    }
}
