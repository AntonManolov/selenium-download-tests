package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DownloadTest {

    ChromeDriver driver;
    String downloadPath = System.getProperty("user.dir") + "\\downloads";

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("download.default_directory=" + downloadPath);
        options.addArguments("download.prompt_for_download=false");
        options.addArguments("safebrowsing.enabled=true");
        driver = new ChromeDriver(options);
        File dir = new File(downloadPath);
        if (!dir.exists()) dir.mkdirs();
    }

    @Test
    public void downloadPdfSuccessfully() throws InterruptedException {
        driver.get("https://file-examples.com/wp-content/uploads/2017/10/file-example_PDF_1MB.pdf");
        File downloadedFile = new File(downloadPath + "\\file-example_PDF_1MB.pdf");
        int attempts = 0;
        while (!downloadedFile.exists() && attempts < 10) {
            Thread.sleep(1000);
            attempts++;
        }
        assertTrue(downloadedFile.exists(), "File was not downloaded");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
