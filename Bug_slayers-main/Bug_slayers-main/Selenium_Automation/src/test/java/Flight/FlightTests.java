package Flight;

import Base.baseTest;
import Pages.BookingPage;
import Pages.DashboardPage;
import Pages.FlightsPage;
import Pages.SearchResultsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class
FlightTests extends baseTest {

    // login -> Services -> Flights -> search Cairo to Dubai
    public SearchResultsPage searchForFlights(){
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // wait until the Services menu is ready
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Services']")));

        FlightsPage flightsPage = dashboardPage.clickOnFlightLink();
        flightsPage.selectFrom("Cairo");
        flightsPage.selectTo("Dubai");
        flightsPage.selectDepartureDate();
        return flightsPage.clickOnSearchButton();
    }

    @Test(priority = 1)
    public void TC03_availableFlightsAreDisplayed(){
        SearchResultsPage searchResultsPage = searchForFlights();
        searchResultsPage.waitForResults();

        //Validation
        int numberOfFlights = searchResultsPage.getNumberOfFlights();
        Assert.assertTrue(numberOfFlights > 0, "No flights are displayed");

        String resultsText = searchResultsPage.getPageText();
        Assert.assertTrue(resultsText.contains("Cairo") || resultsText.contains("CAI"));
        Assert.assertTrue(resultsText.contains("Dubai") || resultsText.contains("DXB"));
    }

    @Test(priority = 2)
    public void TC04_selectFlightOpensFlightDetails(){
        SearchResultsPage searchResultsPage = searchForFlights();
        searchResultsPage.waitForResults();
        BookingPage bookingPage = searchResultsPage.clickOnSelectButton();

        //Validation
        Assert.assertTrue(searchResultsPage.isBookingPageDisplayed(), "Flight details page did not open");

        String detailsText = searchResultsPage.getPageText();
        Assert.assertTrue(detailsText.contains("Cairo") || detailsText.contains("CAI"));
        Assert.assertTrue(detailsText.contains("Dubai") || detailsText.contains("DXB"));
    }
}
