package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {
    WebDriver driver;
    WebDriverWait wait;
    
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        // ✅ VERIFY: Login successful - wait for dashboard to load
        try {
            // Wait until URL is NOT the login page
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
            System.out.println("✅ Login Verification: Redirected from login page");
            
            // Wait for Services menu to be visible (confirms dashboard loaded)
            wait.until(ExpectedConditions.visibilityOfElementLocated(serviceButton));
            System.out.println("✅ Login Verification: Dashboard loaded successfully");
            System.out.println("🔍 Current URL: " + driver.getCurrentUrl());
            
        } catch (Exception e) {
            String currentUrl = driver.getCurrentUrl();
            System.out.println("❌ LOGIN FAILED: Dashboard did not load");
            System.out.println("🔍 Current URL: " + currentUrl);
            System.out.println("🔍 Page Title: " + driver.getTitle());
            
            if (currentUrl.contains("/login")) {
                throw new RuntimeException("❌ CRITICAL: Still on login page - Login credentials may be invalid or sign-in button didn't work");
            } else {
                throw new RuntimeException("❌ CRITICAL: Redirected but dashboard elements not found on: " + currentUrl);
            }
        }
    }

    private By serviceButton = By.xpath("//span[text()='Services']");
    public By flightLink = By.xpath("//span[text()='Flights']");
    
    public void clickOnServiceButton(){
        driver.findElement(serviceButton).click();
    }
    
    public FlightsPage clickOnFlightLink(){
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(serviceButton)).perform();
        driver.findElement(flightLink).click();
        return new FlightsPage(driver);
    }
}
