package Customer;

import Base.baseTest;
import Pages.CustomerPage;
import Pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerTests extends baseTest {

    @Test(priority = 1, description = "Verify customer can update profile information")
    public void testUpdateCustomerProfile() {
        // Login
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // Navigate to customer profile (this is example - actual navigation may differ)
        // For now, creating customer page instance
        CustomerPage customerPage = new CustomerPage(driver);

        // Update customer information
        String newName = "Test Customer";
        String newPhone = "+20123456789";
        
        customerPage.enterCustomerName(newName);
        customerPage.enterPhone(newPhone);
        customerPage.enterCity("Cairo");
        customerPage.selectCountry("Egypt");
        customerPage.clickUpdate();

        // Validation
        Assert.assertTrue(customerPage.isSuccessMessageDisplayed(), 
            "Success message should be displayed after update");
    }

    @Test(priority = 2, description = "Verify customer profile displays correct information")
    public void testViewCustomerProfile() {
        // Login
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // Navigate to customer profile
        CustomerPage customerPage = new CustomerPage(driver);

        // Validation
        String customerName = customerPage.getCustomerName();
        String email = customerPage.getEmail();

        Assert.assertFalse(customerName.isEmpty(), "Customer name should not be empty");
        Assert.assertFalse(email.isEmpty(), "Email should not be empty");
        Assert.assertTrue(email.contains("@"), "Email should contain @ symbol");
    }

    @Test(priority = 3, description = "Verify customer profile image is displayed")
    public void testCustomerProfileImage() {
        // Login
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // Navigate to customer profile
        CustomerPage customerPage = new CustomerPage(driver);

        // Validation
        Assert.assertTrue(customerPage.isProfileImageDisplayed(), 
            "Customer profile image should be displayed");
    }
}
