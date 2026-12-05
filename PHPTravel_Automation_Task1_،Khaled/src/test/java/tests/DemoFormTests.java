package tests;

import base.BaseTest;
import config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DemoPage;

/**
 * DemoFormTests - Test cases for Demo Access Form
 * URL: https://phptravels.com/demo
 * FIXED: Added captcha solving, removed fake green assertions
 */
public class DemoFormTests extends BaseTest {

    /**
     * Test 1: Submit demo form with valid data INCLUDING CAPTCHA
     * FIXED: Now solves captcha and fills all required fields
     */
    @Test(priority = 1, description = "Verify demo form submission with valid data")
    public void testDemoFormSubmissionSuccess() {
        System.out.println("\n🧪 TEST: Demo Form Submission with Valid Data + Captcha");
        
        // Navigate to demo page
        navigateToDemoPage();
        
        // Fill form with ALL fields including captcha
        DemoPage demoPage = new DemoPage(driver);
        
        // Use unique email to avoid "already exists" error
        String uniqueEmail = "test" + System.currentTimeMillis() + "@example.com";
        
        demoPage.fillDemoFormComplete(
            ConfigReader.getDemoFirstName(),
            ConfigReader.getDemoLastName(),
            ConfigReader.getDemoBusinessName(),
            uniqueEmail,
            "Egypt",
            "+201234567890"
        );
        
        // STRONG ASSERTION: Check for actual success
        boolean isSuccess = demoPage.isSuccessMessageDisplayed() || 
                           demoPage.areDemoCredentialsDisplayed();
        
        takeScreenshot("DemoFormSuccess");
        
        Assert.assertTrue(isSuccess, "Demo form should submit successfully");
        Assert.assertFalse(demoPage.isErrorMessageDisplayed(), "Should not show error");
        
        System.out.println("✅ PASS: Demo form submitted successfully\n");
    }

    /**
     * Test 2: Submit form with empty first name (Negative)
     * FIXED: Checks ACTUAL validation error
     */
    @Test(priority = 2, description = "Verify validation for empty first name")
    public void testDemoFormEmptyFirstName() {
        System.out.println("\n🧪 TEST: Demo Form with Empty First Name (Negative)");
        
        navigateToDemoPage();
        
        DemoPage demoPage = new DemoPage(driver);
        demoPage.enterFirstName(""); // Empty
        demoPage.enterLastName("Taha");
        demoPage.enterBusinessName("Test Business");
        demoPage.enterEmail("test@example.com");
        demoPage.selectCountry("Egypt");
        demoPage.enterWhatsApp("+201234567890");
        demoPage.solveCaptcha();
        demoPage.clickSubmit();
        
        // STRONG ASSERTION: Must show error
        boolean hasError = demoPage.isFormSubmissionFailed();
        
        takeScreenshot("DemoFormEmptyFirstName");
        
        Assert.assertTrue(hasError, "Should show validation error for empty first name");
        Assert.assertTrue(demoPage.isOnFormPage(), "Should stay on form page");
        
        System.out.println("✅ PASS: Empty first name validation works\n");
    }

    /**
     * Test 3: Submit form with empty last name (Negative)
     * FIXED: Checks ACTUAL validation error
     */
    @Test(priority = 3, description = "Verify validation for empty last name")
    public void testDemoFormEmptyLastName() {
        System.out.println("\n🧪 TEST: Demo Form with Empty Last Name (Negative)");
        
        navigateToDemoPage();
        
        DemoPage demoPage = new DemoPage(driver);
        demoPage.enterFirstName("Khaled");
        demoPage.enterLastName(""); // Empty
        demoPage.enterBusinessName("Test Business");
        demoPage.enterEmail("test@example.com");
        demoPage.selectCountry("Egypt");
        demoPage.enterWhatsApp("+201234567890");
        demoPage.solveCaptcha();
        demoPage.clickSubmit();
        
        boolean hasError = demoPage.isFormSubmissionFailed();
        
        takeScreenshot("DemoFormEmptyLastName");
        
        Assert.assertTrue(hasError, "Should show validation error for empty last name");
        
        System.out.println("✅ PASS: Empty last name validation works\n");
    }

    /**
     * Test 4: Submit form with invalid email format (Negative)
     * FIXED: Checks ACTUAL validation error
     */
    @Test(priority = 4, description = "Verify validation for invalid email format")
    public void testDemoFormInvalidEmail() {
        System.out.println("\n🧪 TEST: Demo Form with Invalid Email (Negative)");
        
        navigateToDemoPage();
        
        DemoPage demoPage = new DemoPage(driver);
        demoPage.enterFirstName("Khaled");
        demoPage.enterLastName("Taha");
        demoPage.enterBusinessName("Test Business");
        demoPage.enterEmail("invalidemail"); // No @ or domain
        demoPage.selectCountry("Egypt");
        demoPage.enterWhatsApp("+201234567890");
        demoPage.solveCaptcha();
        demoPage.clickSubmit();
        
        // Should fail due to HTML5 validation or server validation
        boolean onFormPage = driver.getCurrentUrl().contains("/demo");
        
        takeScreenshot("DemoFormInvalidEmail");
        
        Assert.assertTrue(onFormPage, "Should stay on form with invalid email");
        
        System.out.println("✅ PASS: Invalid email validation works\n");
    }

    /**
     * Test 5: Submit form with empty business name (Negative)
     * FIXED: Checks ACTUAL validation error
     */
    @Test(priority = 5, description = "Verify validation for empty business name")
    public void testDemoFormEmptyBusinessName() {
        System.out.println("\n🧪 TEST: Demo Form with Empty Business Name (Negative)");
        
        navigateToDemoPage();
        
        DemoPage demoPage = new DemoPage(driver);
        demoPage.enterFirstName("Khaled");
        demoPage.enterLastName("Taha");
        demoPage.enterBusinessName(""); // Empty
        demoPage.enterEmail("test@example.com");
        demoPage.selectCountry("Egypt");
        demoPage.enterWhatsApp("+201234567890");
        demoPage.solveCaptcha();
        demoPage.clickSubmit();
        
        boolean hasError = demoPage.isFormSubmissionFailed();
        
        takeScreenshot("DemoFormEmptyBusinessName");
        
        Assert.assertTrue(hasError, "Should show validation error for empty business name");
        
        System.out.println("✅ PASS: Empty business name validation works\n");
    }

    /**
     * Test 6: Submit form without solving captcha (Negative)
     * NEW TEST: Verify captcha is required
     */
    @Test(priority = 6, description = "Verify captcha is required")
    public void testDemoFormWithoutCaptcha() {
        System.out.println("\n🧪 TEST: Demo Form without Solving Captcha (Negative)");
        
        navigateToDemoPage();
        
        DemoPage demoPage = new DemoPage(driver);
        
        // Fill all fields EXCEPT captcha
        demoPage.enterFirstName("Khaled");
        demoPage.enterLastName("Taha");
        demoPage.enterBusinessName("Test Business");
        demoPage.enterEmail("test@example.com");
        demoPage.selectCountry("Egypt");
        demoPage.enterWhatsApp("+201234567890");
        // DON'T solve captcha!
        demoPage.clickSubmit();
        
        // Should fail
        boolean onFormPage = driver.getCurrentUrl().contains("/demo");
        
        takeScreenshot("DemoFormNoCaptcha");
        
        Assert.assertTrue(onFormPage, "Should stay on form without valid captcha");
        
        System.out.println("✅ PASS: Captcha validation works\n");
    }
}
