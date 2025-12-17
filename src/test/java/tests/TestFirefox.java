import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class TestFirefox {
    public static void main(String[] args) {

        // Path to geckodriver.exe
        System.setProperty("webdriver.gecko.driver", "C:\\tools\\geckodriver.exe");

        // Firefox options with explicit binary path
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe"); // adjust if necessary

        WebDriver driver = new FirefoxDriver(options);

        driver.get("https://www.google.com");

        System.out.println(driver.getTitle());

        driver.quit();
    }
}

