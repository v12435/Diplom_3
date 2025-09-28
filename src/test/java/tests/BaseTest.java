package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.stream.Collectors;

@ExtendWith(AllureJunit5.class)
public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome"); // по умолчанию Chrome
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        switch (browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions ffOptions = new FirefoxOptions();
                if (headless) ffOptions.addArguments("--headless");
                driver = new FirefoxDriver(ffOptions);
                break;

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chOptions = new ChromeOptions();
                if (headless) chOptions.addArguments("--headless=new");
                driver = new ChromeDriver(chOptions);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            try {
                attachScreenshot();
                attachPageSource();
                attachBrowserLogs();
            } catch (Exception ignored) {
            } finally {
                try {
                    driver.quit();
                } catch (Exception ignored) {
                }
            }
        }
    }

    private void attachScreenshot() {
        try {
            if (driver instanceof TakesScreenshot) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Screenshot", "image/png",
                        new ByteArrayInputStream(screenshot), "png");
            }
        } catch (Exception ignored) {
        }
    }

    private void attachPageSource() {
        try {
            String pageSource = driver.getPageSource();
            Allure.addAttachment("Page Source", "text/html",
                    new ByteArrayInputStream(pageSource.getBytes(StandardCharsets.UTF_8)), "html");
        } catch (Exception ignored) {
        }
    }

    private void attachBrowserLogs() {
        try {
            LogEntries logEntries = driver.manage().logs().get(LogType.BROWSER);
            String logs = logEntries.getAll().stream()
                    .map(LogEntry::toString)
                    .collect(Collectors.joining("\n"));
            Allure.addAttachment("Browser console logs", "text/plain",
                    new ByteArrayInputStream(logs.getBytes(StandardCharsets.UTF_8)), "txt");
        } catch (Exception e) {
            Allure.addAttachment("Browser console logs", "text/plain",
                    new ByteArrayInputStream("Не удалось получить логи".getBytes(StandardCharsets.UTF_8)), "txt");
        }
    }
}
