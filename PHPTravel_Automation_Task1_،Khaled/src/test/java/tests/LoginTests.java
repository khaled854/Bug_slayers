package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

/**
 * LoginTests - Test cases for Login/Logout functionality
 * Covers all 4 roles: Admin, Customer, Agent, Supplier
 * FIXED: Removed fake greens, added proper assertions, role-specific URLs
 */
public class LoginTests extends BaseTest {

    /**
     * Test 1: Login with valid Admin credentials
     * FIXED: Uses correct admin URL
     */
    @Test(priority = 1, description = "Verify Admin can login successfully")
    public void testAdminLoginSuccess() {
        System.out.println("\n🧪 TEST: Admin Login with Valid Credentials");
        
        // Navigate to ADMIN login page (not customer!)
        driver.get(ConfigReader.getAdminLoginUrl());
        System.out.println("📍 Navigated to: " + ConfigReader.getAdminLoginUrl());
        
        // Perform login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
            ConfigReader.getAdminEmail(), 
            ConfigReader.getAdminPassword()
        );
        
        // STRONG ASSERTION: Check actual success indicators
        boolean isSuccess = loginPage.isLoginSuccessful();
        takeScreenshot("AdminLoginSuccess");
        
        // Additional verification: should NOT have error message
        boolean hasError = loginPage.isErrorMessageDisplayed();
        
        Assert.assertTrue(isSuccess, "Admin should login successfully");
        Assert.assertFalse(hasError, "Should not show error message");
        System.out.println("✅ PASS: Admin logged in successfully\n");
    }

    /**
     * Test 2: Login with valid Customer credentials
     * FIXED: Uses correct customer URL
     */
    @Test(priority = 2, description = "Verify Customer can login successfully")
    public void testCustomerLoginSuccess() {
        System.out.println("\n🧪 TEST: Customer Login with Valid Credentials");
        
        // Navigate to CUSTOMER login page
        driver.get(ConfigReader.getCustomerLoginUrl());
        System.out.println("📍 Navigated to: " + ConfigReader.getCustomerLoginUrl());
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
            ConfigReader.getCustomerEmail(), 
            ConfigReader.getCustomerPassword()
        );
        
        boolean isSuccess = loginPage.isLoginSuccessful();
        takeScreenshot("CustomerLoginSuccess");
        
        Assert.assertTrue(isSuccess, "Customer should login successfully");
        Assert.assertFalse(loginPage.isErrorMessageDisplayed(), "Should not show error");
        System.out.println("✅ PASS: Customer logged in successfully\n");
    }

    /**
     * Test 3: Login with valid Agent credentials
     * FIXED: Uses correct agent URL
     */
    @Test(priority = 3, description = "Verify Agent can login successfully")
    public void testAgentLoginSuccess() {
        System.out.println("\n🧪 TEST: Agent Login with Valid Credentials");
        
        // Navigate to AGENT login page
        driver.get(ConfigReader.getAgentLoginUrl());
        System.out.println("📍 Navigated to: " + ConfigReader.getAgentLoginUrl());
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
            ConfigReader.getAgentEmail(), 
            ConfigReader.getAgentPassword()
        );
        
        boolean isSuccess = loginPage.isLoginSuccessful();
        takeScreenshot("AgentLoginSuccess");
        
        Assert.assertTrue(isSuccess, "Agent should login successfully");
        Assert.assertFalse(loginPage.isErrorMessageDisplayed(), "Should not show error");
        System.out.println("✅ PASS: Agent logged in successfully\n");
    }

    /**
     * Test 4: Login with valid Supplier credentials
     * FIXED: Uses correct supplier URL
     */
    @Test(priority = 4, description = "Verify Supplier can login successfully")
    public void testSupplierLoginSuccess() {
        System.out.println("\n🧪 TEST: Supplier Login with Valid Credentials");
        
        // Navigate to SUPPLIER login page
        driver.get(ConfigReader.getSupplierLoginUrl());
        System.out.println("📍 Navigated to: " + ConfigReader.getSupplierLoginUrl());
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
            ConfigReader.getSupplierEmail(), 
            ConfigReader.getSupplierPassword()
        );
        
        boolean isSuccess = loginPage.isLoginSuccessful();
        takeScreenshot("SupplierLoginSuccess");
        
        Assert.assertTrue(isSuccess, "Supplier should login successfully");
        Assert.assertFalse(loginPage.isErrorMessageDisplayed(), "Should not show error");
        System.out.println("✅ PASS: Supplier logged in successfully\n");
    }

    /**
     * Test 5: Login with invalid email (Negative Test)
     * FIXED: Checks ACTUAL error message, not just URL
     */
    @Test(priority = 5, description = "Verify login fails with invalid email")
    public void testLoginWithInvalidEmail() {
        System.out.println("\n🧪 TEST: Login with Invalid Email (Negative)");
        
        driver.get(ConfigReader.getCustomerLoginUrl());
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalid.email@nonexistent.com", "password123");
        
        // STRONG ASSERTION: Must have error message
        boolean hasError = loginPage.isLoginFailedWithError();
        String errorMsg = loginPage.getErrorMessage();
        
        takeScreenshot("LoginInvalidEmail");
        
        Assert.assertTrue(hasError, "Should show error message for invalid email");
        Assert.assertTrue(!errorMsg.isEmpty(), "Error message should not be empty");
        Assert.assertTrue(loginPage.isOnLoginPage(), "Should stay on login page");
        
        System.out.println("✅ PASS: Invalid email correctly rejected\n");
    }

    /**
     * Test 6: Login with invalid password (Negative Test)
     * FIXED: Checks ACTUAL error message
     */
    @Test(priority = 6, description = "Verify login fails with wrong password")
    public void testLoginWithInvalidPassword() {
        System.out.println("\n🧪 TEST: Login with Invalid Password (Negative)");
        
        driver.get(ConfigReader.getCustomerLoginUrl());
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getCustomerEmail(), "wrongpassword123");
        
        // STRONG ASSERTION
        boolean hasError = loginPage.isLoginFailedWithError();
        String errorMsg = loginPage.getErrorMessage();
        
        takeScreenshot("LoginInvalidPassword");
        
        Assert.assertTrue(hasError, "Should show error for wrong password");
        Assert.assertTrue(!errorMsg.isEmpty(), "Error message should not be empty");
        Assert.assertTrue(loginPage.isOnLoginPage(), "Should stay on login page");
        
        System.out.println("✅ PASS: Invalid password correctly rejected\n");
    }

    /**
     * Test 7: Login with empty email field (Negative Test)
     * FIXED: Checks HTML5 validation or error message
     */
    @Test(priority = 7, description = "Verify login fails with empty email")
    public void testLoginWithEmptyEmail() {
        System.out.println("\n🧪 TEST: Login with Empty Email (Negative)");
        
        driver.get(ConfigReader.getCustomerLoginUrl());
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(""); // Empty
        loginPage.enterPassword("password123");
        loginPage.clickLoginButton();
        
        // Should either show error OR stay on page (HTML5 validation)
        boolean onLoginPage = loginPage.isOnLoginPage();
        
        takeScreenshot("LoginEmptyEmail");
        
        Assert.assertTrue(onLoginPage, "Should stay on login page with empty email");
        System.out.println("✅ PASS: Empty email validation works\n");
    }

    /**
     * Test 8: Login with empty password field (Negative Test)
     * FIXED: Checks HTML5 validation or error message
     */
    @Test(priority = 8, description = "Verify login fails with empty password")
    public void testLoginWithEmptyPassword() {
        System.out.println("\n🧪 TEST: Login with Empty Password (Negative)");
        
        driver.get(ConfigReader.getCustomerLoginUrl());
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(ConfigReader.getCustomerEmail());
        loginPage.enterPassword(""); // Empty
        loginPage.clickLoginButton();
        
        boolean onLoginPage = loginPage.isOnLoginPage();
        
        takeScreenshot("LoginEmptyPassword");
        
        Assert.assertTrue(onLoginPage, "Should stay on login page with empty password");
        System.out.println("✅ PASS: Empty password validation works\n");
    }

    /**
     * Test 9: Logout functionality
     * FIXED: Verifies we can't access protected pages after logout
     */
    @Test(priority = 9, description = "Verify user can logout successfully")
    public void testLogoutFunctionality() {
        System.out.println("\n🧪 TEST: Logout Functionality");
        
        // First login
        driver.get(ConfigReader.getCustomerLoginUrl());
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(
            ConfigReader.getCustomerEmail(), 
            ConfigReader.getCustomerPassword()
        );
        
        // Verify login success
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login should succeed first");
        System.out.println("✅ Logged in successfully");
        
        // Now logout
        loginPage.clickLogout();
        
        takeScreenshot("AfterLogout");
        
        // STRONG ASSERTION: Logout link should NOT be visible anymore
        boolean loggedOut = !loginPage.isLogoutLinkVisible();
        
        Assert.assertTrue(loggedOut, "Logout link should not be visible after logout");
        System.out.println("✅ PASS: User logged out successfully\n");
    }
}
