import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DownloadNextLevelPDFTest {

    private WebDriver driver;
    private final String downloadDir =
            System.getProperty("user.dir") + File.separator + "downloads";

    @Test
    void downloadNextLevelPdf() {
        new File(downloadDir).mkdirs();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir);
        prefs.put("download.prompt_for_download", false);
        prefs.put("plugins.always_open_pdf_externally", true);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.w3.org/WAI/ER/tests/xhtml/testfiles/resources/pdf/dummy.pdf");

        File downloadedFile = waitForFile(downloadDir, ".pdf", 30);
        assertTrue(downloadedFile.exists());

        driver.quit();
    }

    private File waitForFile(String dir, String extension, int timeoutSeconds) {
        File folder = new File(dir);
        long end = System.currentTimeMillis() + timeoutSeconds * 1000L;

        while (System.currentTimeMillis() < end) {
            File[] files = folder.listFiles((d, name) -> name.endsWith(extension));
            if (files != null && files.length > 0) {
                return files[0];
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException ignored) {}
        }
        throw new RuntimeException("File not downloaded");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

