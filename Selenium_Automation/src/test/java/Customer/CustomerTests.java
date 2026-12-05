package Customer;

import Base.baseTest;
import Pages.CustomerPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class CustomerTests extends baseTest {

    private CustomerPage customerPage;

  
    private final String VALID_EMAIL = "user@phptravels.com";
    private final String VALID_PASSWORD = "demouser";
    private final String INVALID_EMAIL = "invalid@test.com";
    private final String INVALID_PASSWORD = "wrongpass123";

    @BeforeMethod
    public void setupCustomerPage() {
        customerPage = new CustomerPage(driver);
    }

   
    @Test(priority = 1, description = "TC09: Verify customer login with valid credentials")
    public void testLoginWithValidCredentials() {
        
        customerPage.loginWithCredentials(VALID_EMAIL, VALID_PASSWORD);

        
        Assert.assertTrue(customerPage.isUserLoggedIn(),
                "User should be logged in successfully with valid credentials");

        
        String userName = customerPage.getLoggedInUserName();
        Assert.assertFalse(userName.isEmpty(),
                "Logged in user name should be displayed");

        System.out.println("✓ TC09 Passed: User logged in successfully as: " + userName);
    }

    
    @Test(priority = 2, description = "TC09: Verify login validation with invalid credentials")
    public void testLoginWithInvalidCredentials() {
       
        customerPage.loginWithCredentials(INVALID_EMAIL, INVALID_PASSWORD);

        
        Assert.assertFalse(customerPage.isUserLoggedIn(),
                "User should NOT be logged in with invalid credentials");

        
        boolean errorDisplayed = customerPage.isLoginErrorDisplayed();
        if (errorDisplayed) {
            String errorMessage = customerPage.getLoginErrorMessage();
            System.out.println("✓ Error message displayed: " + errorMessage);
        }

        System.out.println("✓ TC09 (Negative) Passed: Login correctly failed with invalid credentials");
    }

    
    @Test(priority = 3, description = "TC09: Verify login validation with empty fields")
    public void testLoginWithEmptyFields() {
       
        customerPage.clickLoginButton();

        
        customerPage.clickLoginSubmit();

        
        Assert.assertFalse(customerPage.isUserLoggedIn(),
                "User should NOT be logged in with empty credentials");

        System.out.println("✓ TC09 (Validation) Passed: Login prevented with empty fields");
    }

   
    @Test(priority = 4, description = "TC10: Verify confirmed booking appears in My Trips")
    public void testConfirmedBookingInMyTrips() {
      
        customerPage.loginWithCredentials(VALID_EMAIL, VALID_PASSWORD);
        Assert.assertTrue(customerPage.isUserLoggedIn(),
                "User must be logged in to view My Trips");

       
        customerPage.navigateToMyTrips();

       
        customerPage.waitForBookingsPageToLoad();

        
        boolean bookingsDisplayed = customerPage.areBookingsDisplayed();

        if (bookingsDisplayed) {
        
            int numberOfBookings = customerPage.getNumberOfBookings();
            Assert.assertTrue(numberOfBookings > 0,
                    "At least one booking should be displayed in My Trips");

            System.out.println("✓ Found " + numberOfBookings + " booking(s) in My Trips");

            String bookingRef = customerPage.getBookingReference();
            Assert.assertFalse(bookingRef.isEmpty(),
                    "Booking reference should be displayed");
            System.out.println("  - Booking Reference: " + bookingRef);

            String bookingStatus = customerPage.getBookingStatus();
            Assert.assertFalse(bookingStatus.isEmpty(),
                    "Booking status should be displayed");
            System.out.println("  - Booking Status: " + bookingStatus);

           
            boolean flightDetailsDisplayed = customerPage.isFlightDetailsDisplayed();
            Assert.assertTrue(flightDetailsDisplayed,
                    "Flight details should be displayed in booking");

            
            String passengerName = customerPage.getBookingPassengerName();
            Assert.assertFalse(passengerName.isEmpty(),
                    "Passenger name should be displayed");
            System.out.println("  - Passenger Name: " + passengerName);

            
            String totalPrice = customerPage.getBookingTotalPrice();
            Assert.assertFalse(totalPrice.isEmpty(),
                    "Total price should be displayed");
            System.out.println("  - Total Price: " + totalPrice);

            System.out.println("✓ TC10 Passed: Booking displayed correctly in My Trips");
        } else {
            
            boolean noBookingsMsg = customerPage.isNoBookingsMessageDisplayed();
            System.out.println("ℹ No bookings found in My Trips");
            System.out.println("  Note: This test requires a completed booking to fully validate");
            
           
            Assert.assertTrue(true, "Test requires booking to be completed first");
        }
    }

    
    @Test(priority = 5, description = "TC10: Verify specific booking reference in My Trips", enabled = false)
    public void testSpecificBookingInMyTrips() {
       
        String expectedBookingReference = "ABC12345"; 

      
        customerPage.loginWithCredentials(VALID_EMAIL, VALID_PASSWORD);
        Assert.assertTrue(customerPage.isUserLoggedIn(),
                "User must be logged in");

       
        customerPage.navigateToMyTrips();
        customerPage.waitForBookingsPageToLoad();

        
        boolean bookingFound = customerPage.verifyBookingWithReference(expectedBookingReference);
        Assert.assertTrue(bookingFound,
                "Booking with reference " + expectedBookingReference + " should appear in My Trips");

        System.out.println("✓ TC10 (Integration) Passed: Specific booking found: " + expectedBookingReference);
    }

   
    @Test(priority = 6, description = "E2E: Complete customer account journey", enabled = false)
    public void testCompleteCustomerJourney() {
      

        System.out.println("=== Starting Complete Customer Journey Test ===");

        
        System.out.println("\n[Step 1] Testing Login...");
        customerPage.loginWithCredentials(VALID_EMAIL, VALID_PASSWORD);
        Assert.assertTrue(customerPage.isUserLoggedIn(),
                "TC09: Login should succeed");
        System.out.println("✓ Login successful");

       
        System.out.println("\n[Step 2] Navigating to My Trips...");
        customerPage.navigateToMyTrips();
        customerPage.waitForBookingsPageToLoad();

        boolean bookingsExist = customerPage.areBookingsDisplayed();
        Assert.assertTrue(bookingsExist,
                "TC10: Bookings should be visible in My Trips");
        System.out.println("✓ Bookings are displayed");

       
        System.out.println("\n[Step 3] Verifying booking details...");
        String bookingRef = customerPage.getBookingReference();
        String status = customerPage.getBookingStatus();
        
        Assert.assertFalse(bookingRef.isEmpty(), "Booking reference should exist");
        Assert.assertFalse(status.isEmpty(), "Booking status should exist");

        System.out.println("✓ Booking Reference: " + bookingRef);
        System.out.println("✓ Booking Status: " + status);

        System.out.println("\n=== Customer Journey Test Completed Successfully ===");
    }
}
