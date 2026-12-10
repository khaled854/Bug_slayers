package Login;

import Base.baseTest;
import Pages.DashboardPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Login Test Suite
 * Tests various login scenarios including valid/invalid credentials
 * 
 * Test Coverage:
 * - Valid login credentials
 * - Invalid email
 * - Invalid password
 * - Empty email field
 * - Empty password field
 */
public class LoginTests extends baseTest {

    /**
     * TC01: Valid Login Test
     * Verifies successful login with correct credentials
     */
    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        System.out.println("\n========== TC01: Valid Login Test ==========");
        
        // Dismiss demo warning modal
        loginPage.clickOnUnderstandButton();
        
        // Enter valid credentials
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        
        // Click sign in
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();
        
        // ✅ VERIFY: Login successful - URL changed from /login
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("/login"), 
            "❌ Login failed: Still on login page after entering valid credentials");
        System.out.println("✅ Assertion PASSED: Redirected from login page to: " + currentUrl);
        
        // ✅ VERIFY: Dashboard elements visible
        Assert.assertTrue(driver.findElement(By.xpath("//span[text()='Services']")).isDisplayed(),
            "❌ Dashboard not loaded: Services menu not visible");
        System.out.println("✅ Assertion PASSED: Dashboard loaded successfully");
        
        System.out.println("========== TC01: PASSED ==========\n");
    }

    /**
     * TC02: Invalid Email Test
     * Verifies login fails with invalid email
     */
    @Test(priority = 2, description = "Verify login fails with invalid email")
    public void testInvalidEmail() {
        System.out.println("\n========== TC02: Invalid Email Test ==========");
        
        // Dismiss demo warning modal
        loginPage.clickOnUnderstandButton();
        
        // Enter invalid email with valid password
        loginPage.insertEmail("invalid@wrongdomain.com");
        loginPage.insertPassword("demouser");
        
        // Click sign in - expecting failure (don't create DashboardPage)
        loginPage.clickOnSignInButtonExpectingFailure();
        
        // Wait for page to process
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // ✅ VERIFY: Login failed - still on login page or error message shown
        String currentUrl = driver.getCurrentUrl();
        boolean stillOnLoginPage = currentUrl.contains("/login");
        boolean errorVisible = driver.findElements(By.xpath("//*[contains(text(),'Invalid') or contains(text(),'incorrect') or contains(text(),'wrong')]")).size() > 0;
        
        Assert.assertTrue(stillOnLoginPage || errorVisible,
            "❌ Expected to remain on login page or see error message with invalid email");
        System.out.println("✅ Assertion PASSED: Login rejected with invalid email");
        System.out.println("🔍 Current URL: " + currentUrl);
        
        System.out.println("========== TC02: PASSED ==========\n");
    }

    /**
     * TC03: Invalid Password Test
     * Verifies login fails with invalid password
     */
    @Test(priority = 3, description = "Verify login fails with invalid password")
    public void testInvalidPassword() {
        System.out.println("\n========== TC03: Invalid Password Test ==========");
        
        // Dismiss demo warning modal
        loginPage.clickOnUnderstandButton();
        
        // Enter valid email with invalid password
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("wrongpassword123");
        
        // Click sign in - expecting failure (don't create DashboardPage)
        loginPage.clickOnSignInButtonExpectingFailure();
        
        // Wait for page to process
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // ✅ VERIFY: Login failed - still on login page or error message shown
        String currentUrl = driver.getCurrentUrl();
        boolean stillOnLoginPage = currentUrl.contains("/login");
        boolean errorVisible = driver.findElements(By.xpath("//*[contains(text(),'Invalid') or contains(text(),'incorrect') or contains(text(),'wrong')]")).size() > 0;
        
        Assert.assertTrue(stillOnLoginPage || errorVisible,
            "❌ Expected to remain on login page or see error message with invalid password");
        System.out.println("✅ Assertion PASSED: Login rejected with invalid password");
        System.out.println("🔍 Current URL: " + currentUrl);
        
        System.out.println("========== TC03: PASSED ==========\n");
    }

    /**
     * TC04: Empty Email Field Test
     * Verifies login fails when email field is empty
     */
    @Test(priority = 4, description = "Verify login fails with empty email field")
    public void testEmptyEmail() {
        System.out.println("\n========== TC04: Empty Email Test ==========");
        
        // Dismiss demo warning modal
        loginPage.clickOnUnderstandButton();
        
        // Enter only password, leave email empty
        loginPage.insertEmail("");
        loginPage.insertPassword("demouser");
        
        // Click sign in - expecting failure (don't create DashboardPage)
        loginPage.clickOnSignInButtonExpectingFailure();
        
        // Wait for page to process
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // ✅ VERIFY: Login failed - still on login page
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/login"),
            "❌ Expected to remain on login page with empty email");
        System.out.println("✅ Assertion PASSED: Cannot login with empty email");
        System.out.println("🔍 Current URL: " + currentUrl);
        
        System.out.println("========== TC04: PASSED ==========\n");
    }

    /**
     * TC05: Empty Password Field Test
     * Verifies login fails when password field is empty
     */
    @Test(priority = 5, description = "Verify login fails with empty password field")
    public void testEmptyPassword() {
        System.out.println("\n========== TC05: Empty Password Test ==========");
        
        // Dismiss demo warning modal
        loginPage.clickOnUnderstandButton();
        
        // Enter only email, leave password empty
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("");
        
        // Click sign in - expecting failure (don't create DashboardPage)
        loginPage.clickOnSignInButtonExpectingFailure();
        
        // Wait for page to process
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // ✅ VERIFY: Login failed - still on login page
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/login"),
            "❌ Expected to remain on login page with empty password");
        System.out.println("✅ Assertion PASSED: Cannot login with empty password");
        System.out.println("🔍 Current URL: " + currentUrl);
        
        System.out.println("========== TC05: PASSED ==========\n");
    }
}
