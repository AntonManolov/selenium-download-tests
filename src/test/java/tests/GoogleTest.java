package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GoogleTest {

    @Test
    public void openGoogleTest() {

        // Path to geckodriver.exe
        System.setProperty("webdriver.gecko.driver", "C:\\tools\\geckodriver.exe");

        // Firefox options with explicit binary path
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe"); // adjust if needed

        WebDriver driver = new FirefoxDriver(options);

        driver.get("https://www.google.com");

        String title = driver.getTitle();
        System.out.println(title);

        // Simple check: page title is Google
        assertEquals("Google", title);

        driver.quit();
    }
}
