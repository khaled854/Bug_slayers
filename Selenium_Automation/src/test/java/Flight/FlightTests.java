package Flight;

import Base.baseTest;
import Pages.BookingPage;
import Pages.DashboardPage;
import Pages.FlightsPage;
import Pages.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class FlightTests extends baseTest {

    private static final String FROM = "Cairo";
    private static final String TO = "Dubai";
    private static final String FROM_CODE = "CAI";
    private static final String TO_CODE = "DXB";

    /** Login -> Services -> Flights -> search Cairo to Dubai -> returns the results page. */
    private SearchResultsPage searchForFlights() {
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        FlightsPage flightsPage = dashboardPage.clickOnFlightLink();
        flightsPage.selectFrom(FROM);
        flightsPage.selectTo(TO);
        flightsPage.selectDepartureDate();
        return flightsPage.clickOnSearchButton();
    }

    @Test(description = "TC03 - Verify that available flights are displayed for the selected search criteria")
    public void TC03_availableFlightsAreDisplayed() {
        SearchResultsPage resultsPage = searchForFlights();

        Assert.assertTrue(resultsPage.waitForFlightResults(),
                "TC03 failed: no flight results appeared after the search.");
        Assert.assertTrue(resultsPage.getFlightsCount() > 0,
                "TC03 failed: the results list is empty.");

        String firstFlight = resultsPage.getFirstFlightText();
        Assert.assertFalse(firstFlight.trim().isEmpty(),
                "TC03 failed: the first flight card has no visible data.");

        Assert.assertTrue(resultsPage.resultsMatchRoute(FROM, FROM_CODE, TO, TO_CODE),
                "TC03 failed: the results do not match the searched route " + FROM + " -> " + TO);
    }

    @Test(description = "TC04 - Verify that selecting a flight opens the correct flight details")
    public void TC04_selectingFlightOpensCorrectDetails() {
        SearchResultsPage resultsPage = searchForFlights();
        Assert.assertTrue(resultsPage.waitForFlightResults(),
                "TC04 failed: no flight results to select from.");

        String resultsUrl = resultsPage.getCurrentUrl();
        String selectedFlight = resultsPage.getFirstFlightText();
        List<String> expected = new ArrayList<>(resultsPage.extractAirportCodes(selectedFlight));
        expected.add(FROM);
        expected.add(TO);

        BookingPage bookingPage = resultsPage.clickOnSelectButton();
        Assert.assertNotNull(bookingPage);

        Assert.assertTrue(resultsPage.isFlightDetailsOpened(resultsUrl),
                "TC04 failed: the flight details / booking page did not open after clicking Select.");
        Assert.assertTrue(resultsPage.detailsPageContainsAny(expected),
                "TC04 failed: the opened details do not match the selected flight " + expected);
    }
}
