package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import java.time.Duration;
import java.util.List;

public class PopupHandlingTest {

    @Test
    void handlePopupsTest() {
        FirefoxOptions options = new FirefoxOptions();

         options.addArguments("--headless");

        WebDriver driver = new FirefoxDriver(options);

        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

            driver.get("https://example.com");

            List<WebElement> popups = driver.findElements(By.cssSelector(".popup, .overlay, .modal"));
            for (WebElement popup : popups) {
                try {
                    popup.click();
                } catch (Exception ignored) {}
            }

            List<WebElement> cookies = driver.findElements(By.cssSelector(".cookie, .cookie-banner, .consent"));
            for (WebElement cookie : cookies) {
                try {
                    cookie.click();
                } catch (Exception ignored) {}
            }

        } finally {
            driver.quit();
        }
    }
}