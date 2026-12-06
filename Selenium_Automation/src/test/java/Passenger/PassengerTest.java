package Passenger;

import Base.baseTest;
import Pages.BookingPage;
import Pages.DashboardPage;
import Pages.FlightsPage;
import Pages.LoginPage;
import Pages.SearchResultsPage;
import org.testng.annotations.Test;

public class PassengerTest extends baseTest {
    @Test
    public void passengerBookingFlow() {

        // 1) Login
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // 2) Services -> Flights
        FlightsPage flightsPage = dashboardPage.clickOnFlightLink();

        // 3) Search flight
        flightsPage.selectFrom("Cairo");
        flightsPage.selectTo("Dubai");
        flightsPage.selectDepartureDate();
        SearchResultsPage searchResultsPage = flightsPage.clickOnSearchButton();

        // 4) Select first flight
        BookingPage bookingPage = searchResultsPage.clickOnSelectButton();

        // 5) Passenger details
        bookingPage.clickOnNextButton1();
        bookingPage.clickOnNextButton2();
        bookingPage.clickOnNextButton3();
        bookingPage.clickOnNextButton4();

        bookingPage.setDateOfBirth("1995", "January", "10");
        bookingPage.setNationality("Egypt");
        bookingPage.setPassportNumber("A12345678");
        bookingPage.setPassportExpiry("2030", "January", "10");
    }
}
