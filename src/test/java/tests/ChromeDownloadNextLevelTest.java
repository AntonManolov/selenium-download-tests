import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ChromeDownloadNextLevelTest {

    @Test
    void downloadSingleFileSuccessfully() throws InterruptedException {
        String downloadDir = System.getProperty("user.dir") + "\\downloads";

        File dir = new File(downloadDir);
        for (File file : dir.listFiles()) file.delete();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.setExperimentalOption("prefs", java.util.Map.of(
                "download.default_directory", downloadDir,
                "download.prompt_for_download", false,
                "plugins.always_open_pdf_externally", true
        ));

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("https://sample-files.com/downloads/documents/pdf/dev-example.pdf");

            File downloadedFile = null;
            int attempts = 0;
            while (attempts < 30) {
                File[] files = dir.listFiles(f -> !f.getName().endsWith(".crdownload"));
                if (files != null && files.length > 0 && files[0].length() > 0) {
                    downloadedFile = files[0];
                    break;
                }
                Thread.sleep(500);
                attempts++;
            }

            assertTrue(downloadedFile != null && downloadedFile.exists() && downloadedFile.length() > 0);
            downloadedFile.delete();

        } finally {
            driver.quit();
        }
    }
}


