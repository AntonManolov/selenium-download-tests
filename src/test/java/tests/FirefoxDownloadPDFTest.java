package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FirefoxDownloadPDFTest {

    private WebDriver driver;
    private final String downloadDir = "C:\\Users\\User\\IdeaProjects\\untitled\\downloads";

    @Test
    void downloadPdfSuccessfully() throws Exception {

        Files.createDirectories(Paths.get(downloadDir));

        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe"); // пътят към твоя Firefox
        options.addArguments("-headless");
        options.addPreference("browser.download.folderList", 2);
        options.addPreference("browser.download.dir", downloadDir);
        options.addPreference("browser.download.useDownloadDir", true);
        options.addPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf");
        options.addPreference("pdfjs.disabled", true);
        options.addPreference("browser.download.manager.showWhenStarting", false);

        driver = new FirefoxDriver(options);

        driver.get("https://www.w3.org/WAI/ER/tests/xhtml/testfiles/resources/pdf/dummy.pdf");

        Path pdf = Paths.get(downloadDir, "dummy.pdf");
        int attempts = 0;
        while (!Files.exists(pdf) && attempts < 20) {
            Thread.sleep(500);
            attempts++;
        }

        assertTrue(Files.exists(pdf));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

