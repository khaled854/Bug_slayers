package base;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ScreenshotUtil;
import java.time.Duration;

/**
 * BaseTest - Parent class for all test classes
 * Contains setup and teardown methods
 */
public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        System.out.println("========================================");
        System.out.println("🚀 Starting Test Setup...");
        System.out.println("========================================");
        
        // Load configuration
        String browser = ConfigReader.getBrowser();
        System.out.println("📌 Browser: " + browser);
        
        // Setup WebDriver
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            
            // Chrome options for stability
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            
            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
        }
        
        // Set implicit wait
        driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(ConfigReader.getImplicitWait()));
        
        // Navigate to main URL
        driver.get(ConfigReader.getURL());
        System.out.println("✅ Navigated to: " + ConfigReader.getURL());
        System.out.println("========================================\n");
    }

    @AfterMethod
    public void tearDown() {
        System.out.println("\n========================================");
        System.out.println("🏁 Cleaning up and closing browser...");
        System.out.println("========================================");
        
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Browser closed successfully\n");
        }
    }

    /**
     * Helper method to take screenshot during test
     */
    protected void takeScreenshot(String testName) {
        ScreenshotUtil.capture(driver, testName);
    }

    /**
     * Navigate to demo page
     */
    protected void navigateToDemoPage() {
        driver.get(ConfigReader.getDemoURL());
        System.out.println("✅ Navigated to Demo page");
    }
}
