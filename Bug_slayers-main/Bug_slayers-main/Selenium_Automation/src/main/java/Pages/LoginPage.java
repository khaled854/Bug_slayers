package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;
    public LoginPage(WebDriver driver){
        this.driver=driver;
    }
    private By emailBox=By.id("email");
    private By passwordBox=By.id("password");
    
    // Alternative locators for email and password fields
    private By emailBoxAlt1 = By.name("email");
    private By emailBoxAlt2 = By.cssSelector("input[type='email']");
    private By emailBoxAlt3 = By.xpath("//input[@placeholder='Email' or @placeholder='email']");
    
    private By passwordBoxAlt1 = By.name("password");
    private By passwordBoxAlt2 = By.cssSelector("input[type='password']");

    private By signInButton=By.xpath("//span[text()='login']");
    private By understandButton=By.id("acknowledgeDemoWarning");
    
    // Alternative locators for the demo warning button
    private By understandButtonAlt1 = By.xpath("//button[contains(text(),'Understand')]");
    private By understandButtonAlt2 = By.xpath("//button[contains(@class,'demo-warning')]");
    private By understandButtonAlt3 = By.cssSelector("button[data-dismiss='modal']");
    public void insertEmail(String mail){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Try multiple locators for email field
        By[] emailLocators = {emailBox, emailBoxAlt1, emailBoxAlt2, emailBoxAlt3};
        WebElement emailField = null;
        
        for (By locator : emailLocators) {
            try {
                emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                System.out.println("✅ Email field found with locator: " + locator);
                break;
            } catch (Exception e) {
                System.out.println("⚠️ Email field not found with locator: " + locator);
                continue;
            }
        }
        
        if (emailField != null) {
            emailField.clear();
            emailField.sendKeys(mail);
            System.out.println("✅ Email entered: " + mail);
        } else {
            System.out.println("❌ ERROR: Could not find email field with any locator!");
            System.out.println("🔍 Current URL: " + driver.getCurrentUrl());
            System.out.println("🔍 Page Source Preview: " + driver.getPageSource().substring(0, Math.min(500, driver.getPageSource().length())));
            throw new RuntimeException("Email field not found on page: " + driver.getCurrentUrl());
        }
    }
    
    public void insertPassword(String password){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Try multiple locators for password field
        By[] passwordLocators = {passwordBox, passwordBoxAlt1, passwordBoxAlt2};
        WebElement passwordField = null;
        
        for (By locator : passwordLocators) {
            try {
                passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                System.out.println("✅ Password field found with locator: " + locator);
                break;
            } catch (Exception e) {
                System.out.println("⚠️ Password field not found with locator: " + locator);
                continue;
            }
        }
        
        if (passwordField != null) {
            passwordField.clear();
            passwordField.sendKeys(password);
            System.out.println("✅ Password entered");
        } else {
            System.out.println("❌ ERROR: Could not find password field with any locator!");
            throw new RuntimeException("Password field not found on page: " + driver.getCurrentUrl());
        }
    }

    public void clickOnUnderstandButton(){
        // Print current URL for debugging
        System.out.println("🔍 Current URL: " + driver.getCurrentUrl());
        System.out.println("🔍 Page Title: " + driver.getTitle());
        
        // Wait for the modal to appear
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // First, check if the modal is displayed
            WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("demoWarningModal")
            ));
            System.out.println("✅ Demo warning modal found and visible");
            
            // Try multiple button locators inside the modal
            By[] buttonLocators = {
                By.id("acknowledgeDemoWarning"),
                By.xpath("//button[@id='acknowledgeDemoWarning']"),
                By.xpath("//div[@id='demoWarningModal']//button[contains(text(),'Understand')]"),
                By.xpath("//div[@id='demoWarningModal']//button[contains(@class,'btn')]"),
                By.cssSelector("#demoWarningModal button"),
                By.xpath("//button[contains(text(),'I Understand')]"),
                By.xpath("//button[contains(text(),'Accept')]"),
                By.xpath("//button[contains(text(),'Close')]")
            };
            
            boolean buttonClicked = false;
            for (By locator : buttonLocators) {
                try {
                    WebElement button = wait.until(ExpectedConditions.elementToBeClickable(locator));
                    button.click();
                    System.out.println("✅ Demo warning dismissed with locator: " + locator);
                    buttonClicked = true;
                    break;
                } catch (Exception e) {
                    System.out.println("⚠️ Button not found with locator: " + locator);
                    continue;
                }
            }
            
            if (!buttonClicked) {
                System.out.println("⚠️ Could not find dismiss button - trying JavaScript click on modal");
                // Try to close modal with JavaScript as fallback
                try {
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("document.getElementById('demoWarningModal').style.display='none';");
                    System.out.println("✅ Modal hidden using JavaScript");
                } catch (Exception jsError) {
                    System.out.println("❌ Could not close modal with JavaScript either");
                }
            }
            
            // Wait for modal to disappear
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("demoWarningModal")));
            System.out.println("✅ Demo warning modal is now closed");
            
        } catch (Exception e) {
            // Modal not present - continue without it
            System.out.println("⚠️ Demo warning modal not found - continuing test");
        }
        
        // Print URL again after dismissing warning
        System.out.println("🔍 URL after dismiss: " + driver.getCurrentUrl());
    }

    /**
     * Click sign-in button and return DashboardPage (for successful login scenarios)
     * This method expects login to succeed and will verify dashboard loaded
     */
    public DashboardPage clickOnSignInButton(){
        performSignInClick();
        return new DashboardPage(driver);
    }
    
    /**
     * Click sign-in button without expecting success (for negative test scenarios)
     * Use this when testing invalid credentials - does not create DashboardPage
     */
    public void clickOnSignInButtonExpectingFailure(){
        performSignInClick();
    }
    
    /**
     * Internal method to perform the actual sign-in button click
     */
    private void performSignInClick(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        // Wait for demo modal to be completely gone (if it was present)
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("demoWarningModal")));
            System.out.println("✅ Confirmed demo modal is not blocking");
        } catch (Exception e) {
            System.out.println("ℹ️ No demo modal to wait for");
        }
        
        // Wait for sign-in button to be clickable
        WebElement signInBtn = wait.until(ExpectedConditions.elementToBeClickable(signInButton));
        
        // Scroll to button to ensure it's in view
        ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView({block: 'center'});", signInBtn);
        
        // Small wait after scroll
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Try normal click first
        try {
            signInBtn.click();
            System.out.println("✅ Sign in button clicked (normal click)");
        } catch (Exception e) {
            // If normal click fails, try JavaScript click
            System.out.println("⚠️ Normal click failed, trying JavaScript click...");
            ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", signInBtn);
            System.out.println("✅ Sign in button clicked (JavaScript click)");
        }
    }

}
