package project.automation.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class Browser {
    private static final Logger LOG = LoggerFactory.getLogger(Browser.class);
    public static WebDriver driver;

    /**
     * Whether to run the browser without a visible window (default false).
     * Set it with -Dheadless=true
     */
    private static final boolean HEADLESS = Boolean.getBoolean("headless");

    /**
     * Opens a new Chrome browser and sets implicit wait to 10s.
     * Run with -Dheadless=true to start Chrome without a window (used in CI).
     */
    public static void openBrowser() {
        LOG.info("Opening chrome (headless: {})", HEADLESS);
        ChromeOptions options = new ChromeOptions();
        if (HEADLESS) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    /**
     * Quit the currently opened browser
     */
    public static void quit() {
        LOG.info("Closing chrome");
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
