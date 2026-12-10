package Debug;

import Base.baseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

/**
 * This test is for debugging - it opens the login page and prints all buttons
 * to help identify the correct locator for the demo warning button
 */
public class PageInspectionTest extends baseTest {

    @Test(description = "Debug test to inspect login page elements")
    public void inspectLoginPage() throws InterruptedException {
        System.out.println("\n=== PAGE INSPECTION TEST ===\n");
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());
        
        // Wait for page to load
        Thread.sleep(3000);
        
        // Print all buttons on the page
        System.out.println("\n--- All Buttons on Page ---");
        List<WebElement> buttons = driver.findElements(By.tagName("button"));
        for (int i = 0; i < buttons.size(); i++) {
            WebElement button = buttons.get(i);
            try {
                String text = button.getText();
                String id = button.getAttribute("id");
                String className = button.getAttribute("class");
                
                System.out.println("Button " + (i+1) + ":");
                System.out.println("  Text: " + text);
                System.out.println("  ID: " + id);
                System.out.println("  Class: " + className);
                System.out.println("  Displayed: " + button.isDisplayed());
                System.out.println();
            } catch (Exception e) {
                // Skip stale elements
            }
        }
        
        // Check for modal/popup
        System.out.println("--- Checking for Modals/Popups ---");
        List<WebElement> modals = driver.findElements(By.cssSelector("[role='dialog'], .modal, .popup"));
        System.out.println("Found " + modals.size() + " modal/popup elements");
        
        // Keep browser open for 10 seconds to allow manual inspection
        System.out.println("\n⏳ Keeping browser open for 10 seconds for manual inspection...");
        Thread.sleep(10000);
        
        System.out.println("✅ Inspection complete!\n");
    }
}
