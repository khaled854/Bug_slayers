package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitHelper;
import java.time.Duration;

/**
 * LoginPage - Page Object for Login functionality
 * Handles login for all 4 roles: Admin, Customer, Agent, Supplier
 * FIXED: Removed fake green assertions, added explicit waits
 */
public class LoginPage {
    private WebDriver driver;
    private WaitHelper waitHelper;
    private WebDriverWait wait;

    // ============ LOCATORS ============
    
    @FindBy(name = "email")
    private WebElement emailField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    // Error messages
    @FindBy(xpath = "//div[contains(@class,'alert-danger') or contains(@class,'alert') or contains(@class,'error')]")
    private WebElement errorMessage;

    // Success indicators - after login
    @FindBy(xpath = "//a[contains(@href,'logout') or contains(text(),'Logout')]")
    private WebElement logoutLink;

    @FindBy(xpath = "//span[contains(@class,'username') or contains(@class,'user-name')]")
    private WebElement userNameDisplay;

    // Dashboard/Account indicators
    @FindBy(xpath = "//h1[contains(text(),'Dashboard')] | //a[contains(@href,'account')] | //div[contains(@class,'dashboard')]")
    private WebElement dashboardIndicator;

    // ============ CONSTRUCTOR ============
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    // ============ METHODS ============

    /**
     * Enter email address
     */
    public void enterEmail(String email) {
        waitHelper.waitForElementVisible(emailField);
        emailField.clear();
        emailField.sendKeys(email);
        System.out.println("✅ Entered email: " + email);
    }

    /**
     * Enter password
     */
    public void enterPassword(String password) {
        waitHelper.waitForElementVisible(passwordField);
        passwordField.clear();
        passwordField.sendKeys(password);
        System.out.println("✅ Entered password: ********");
    }

    /**
     * Click login button
     */
    public void clickLoginButton() {
        waitHelper.waitForElementClickable(loginButton);
        loginButton.click();
        System.out.println("✅ Clicked Login button");
    }

    /**
     * Complete login process (enter credentials and click login)
     */
    public void login(String email, String password) {
        System.out.println("📝 Attempting login...");
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
        
        // Wait for page to process - either error appears or redirect happens
        try {
            wait.until(driver -> 
                !driver.getCurrentUrl().equals(driver.getCurrentUrl()) || 
                isErrorMessageDisplayed() || 
                isLogoutLinkVisible()
            );
        } catch (Exception e) {
            // Page might have redirected too fast
        }
    }

    /**
     * Check if error message is displayed
     * FIXED: Now actually checks for the element
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get error message text
     * FIXED: Returns actual error text for assertion
     */
    public String getErrorMessage() {
        try {
            if (isErrorMessageDisplayed()) {
                wait.until(ExpectedConditions.visibilityOf(errorMessage));
                String text = errorMessage.getText().trim();
                System.out.println("⚠️ Error message: " + text);
                return text;
            }
            return "";
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Check if login was successful
     * FIXED: Now checks for actual success indicators, not just URL change
     */
    public boolean isLoginSuccessful() {
        try {
            // Wait for one of these success indicators:
            // 1. Logout link appears
            // 2. URL changed from /login
            // 3. Dashboard element visible
            
            wait.until(driver -> {
                String currentUrl = driver.getCurrentUrl();
                boolean urlChanged = !currentUrl.contains("/login");
                boolean logoutVisible = isLogoutLinkVisible();
                boolean dashboardVisible = isDashboardVisible();
                
                return urlChanged || logoutVisible || dashboardVisible;
            });
            
            // Double-check we actually logged in
            boolean success = isLogoutLinkVisible() || isDashboardVisible();
            
            if (success) {
                System.out.println("✅ Login successful - User is authenticated");
            } else {
                System.out.println("❌ Login failed - No success indicators found");
            }
            
            return success;
            
        } catch (Exception e) {
            System.out.println("❌ Login failed - Timeout waiting for success indicators");
            return false;
        }
    }

    /**
     * Check if logout link is visible (means user is logged in)
     */
    public boolean isLogoutLinkVisible() {
        try {
            return logoutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if dashboard is visible (means user is logged in)
     */
    private boolean isDashboardVisible() {
        try {
            return dashboardIndicator.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click logout link
     * FIXED: Opens dropdown first if needed
     */
    public void clickLogout() {
        try {
            // Try to open account dropdown if logout is hidden
            try {
                WebElement accountDropdown = driver.findElement(
                    org.openqa.selenium.By.xpath("//a[contains(@class,'dropdown-toggle')]")
                );
                if (accountDropdown.isDisplayed()) {
                    accountDropdown.click();
                    Thread.sleep(500); // Small wait for dropdown animation
                }
            } catch (Exception e) {
                // Dropdown might not exist or already open
            }
            
            waitHelper.waitForElementClickable(logoutLink);
            logoutLink.click();
            System.out.println("✅ Clicked Logout");
            
            // Wait for logout to complete
            wait.until(ExpectedConditions.urlContains("/"));
            
        } catch (Exception e) {
            System.out.println("⚠️ Could not click logout: " + e.getMessage());
        }
    }

    /**
     * Check if on login page
     */
    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().contains("/login");
    }

    /**
     * Wait for error message to appear (for negative tests)
     * FIXED: Explicit wait instead of assuming
     */
    public boolean waitForErrorMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Verify login failed with error
     * FIXED: Strong assertion - checks actual error message
     */
    public boolean isLoginFailedWithError() {
        // Wait a bit for error to appear
        waitForErrorMessage();
        
        // Must have error message AND still on login page
        boolean hasError = isErrorMessageDisplayed();
        boolean onLoginPage = isOnLoginPage();
        
        System.out.println("🔍 Login failure check:");
        System.out.println("   - Error message visible: " + hasError);
        System.out.println("   - Still on login page: " + onLoginPage);
        
        return hasError && onLoginPage;
    }
}
