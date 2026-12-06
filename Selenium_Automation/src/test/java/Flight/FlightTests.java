package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FlightSearchPage;

import java.time.LocalDate;

public class FlightSearchTest extends BaseTest {

    @Test(description = "TC01 - Verify flight search using valid departure, destination and date")
    public void TC01_validFlightSearch() {
        String url = config.getProperty("base.url", "https://phptravels.net/flights");
        int timeout = Integer.parseInt(config.getProperty("timeout.seconds", "15"));

        FlightSearchPage flightPage = new FlightSearchPage(driver, timeout);
        flightPage.open(url);

        String originalUrl = driver.getCurrentUrl();
        LocalDate travelDate = LocalDate.now().plusDays(30);

        flightPage.enterValidSearch("Cairo", "Dubai", travelDate);
        flightPage.submitSearch();

        Assert.assertTrue(
            flightPage.searchOutcomeIsDisplayed(originalUrl),
            "TC01 failed: the search did not navigate to or display a flight-results/empty-results state."
        );
    }

    @Test(description = "TC02 - Verify validation when required flight search fields are missing")
    public void TC02_emptyFlightSearchValidation() {
        String url = config.getProperty("base.url", "https://phptravels.net/flights");
        int timeout = Integer.parseInt(config.getProperty("timeout.seconds", "15"));

        FlightSearchPage flightPage = new FlightSearchPage(driver, timeout);
        flightPage.open(url);
        flightPage.submitEmptySearch();

        Assert.assertTrue(
            flightPage.hasRequiredFieldValidation(),
            "TC02 failed: no required-field validation was detected when the search fields were empty."
        );
    }
}

