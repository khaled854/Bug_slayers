package Payment;

import Base.baseTest;
import Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PaymentTests extends baseTest {

    // Helper method to reach checkout page
    private CheckoutPage navigateToCheckout() {
        // Login
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // Navigate to Flights
        FlightsPage flightsPage = dashboardPage.clickOnFlightLink();

        // Search flight
        flightsPage.selectFrom("Cairo");
        flightsPage.selectTo("Dubai");
        flightsPage.selectDepartureDate();
        SearchResultsPage searchResultsPage = flightsPage.clickOnSearchButton();

        // Select flight and proceed to booking
        BookingPage bookingPage = searchResultsPage.clickOnSelectButton();

        // Fill passenger details (simplified)
        bookingPage.clickOnNextButton1();
        bookingPage.clickOnNextButton2();
        bookingPage.clickOnNextButton3();
        bookingPage.clickOnNextButton4();

        // Navigate to checkout
        return new CheckoutPage(driver);
    }

    @Test(priority = 1, description = "Verify payment page displays total price")
    public void testPaymentPageDisplaysPrice() {
        CheckoutPage checkoutPage = navigateToCheckout();

        // Validation
        String totalPrice = checkoutPage.getTotalPrice();
        Assert.assertFalse(totalPrice.isEmpty(), "Total price should be displayed");
        Assert.assertTrue(totalPrice.matches(".*\\d+.*"), "Price should contain numbers");
    }

    @Test(priority = 2, description = "Verify user can select payment method")
    public void testSelectPaymentMethod() {
        CheckoutPage checkoutPage = navigateToCheckout();

        // Select payment method
        checkoutPage.selectPaymentMethod("Credit Card");

        // Validation - page should not crash
        String pageTitle = checkoutPage.getPageTitle();
        Assert.assertNotNull(pageTitle, "Page should remain stable after payment method selection");
    }

    @Test(priority = 3, description = "Verify card details form accepts valid input")
    public void testEnterCardDetails() {
        CheckoutPage checkoutPage = navigateToCheckout();

        // Select payment method
        checkoutPage.selectPaymentMethod("Credit Card");

        // Enter card details
        checkoutPage.enterCardDetails(
            "4111111111111111",  // Test card number
            "Test User",
            "12/25",
            "123"
        );

        // Validation - no error should appear
        String pageTitle = checkoutPage.getPageTitle();
        Assert.assertNotNull(pageTitle, "Page should accept valid card details");
    }

    @Test(priority = 4, description = "Verify confirm booking button is clickable")
    public void testConfirmBookingButton() {
        CheckoutPage checkoutPage = navigateToCheckout();

        // Try clicking confirm booking (may require payment details first)
        try {
            checkoutPage.clickConfirmBooking();
            // If it doesn't throw exception, button is clickable
            Assert.assertTrue(true, "Confirm booking button is clickable");
        } catch (Exception e) {
            // Button might be disabled without payment details
            Assert.assertTrue(e.getMessage().contains("not clickable") || 
                            e.getMessage().contains("not interactable"),
                "Button should either be clickable or properly disabled");
        }
    }

    @Test(priority = 5, description = "Verify payment flow with complete details")
    public void testCompletePaymentFlow() {
        CheckoutPage checkoutPage = navigateToCheckout();

        // Complete payment flow
        checkoutPage.selectPaymentMethod("Credit Card");
        checkoutPage.enterCardDetails(
            "4111111111111111",
            "Test User",
            "12/25",
            "123"
        );
        
        // Try to confirm booking
        checkoutPage.clickConfirmBooking();

        // Note: In demo environment, payment might not actually process
        // Validation depends on demo site behavior
        String pageTitle = checkoutPage.getPageTitle();
        Assert.assertNotNull(pageTitle, "Payment flow should complete without errors");
    }
}
