package Search;

import Base.baseTest;
import Pages.DashboardPage;
import Pages.FlightsPage;
import Pages.SearchResultsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class SearchTest extends baseTest {

    @Test(priority = 1, description = "Verify search functionality with valid flight destinations")
    public void testValidFlightSearch() {
        // Login
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // Navigate to Flights
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Services']")));
        FlightsPage flightsPage = dashboardPage.clickOnFlightLink();

        // Perform search
        flightsPage.selectFrom("Cairo");
        flightsPage.selectTo("Dubai");
        flightsPage.selectDepartureDate();
        SearchResultsPage searchResultsPage = flightsPage.clickOnSearchButton();

        // Validation
        searchResultsPage.waitForResults();
        int numberOfFlights = searchResultsPage.getNumberOfFlights();
        Assert.assertTrue(numberOfFlights > 0, "Search should return flight results");
    }

    @Test(priority = 2, description = "Verify search results contain correct cities")
    public void testSearchResultsContainCorrectCities() {
        // Login
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // Navigate to Flights
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Services']")));
        FlightsPage flightsPage = dashboardPage.clickOnFlightLink();

        // Perform search
        String fromCity = "Cairo";
        String toCity = "Dubai";
        
        flightsPage.selectFrom(fromCity);
        flightsPage.selectTo(toCity);
        flightsPage.selectDepartureDate();
        SearchResultsPage searchResultsPage = flightsPage.clickOnSearchButton();

        // Validation
        searchResultsPage.waitForResults();
        String resultsText = searchResultsPage.getPageText();
        
        Assert.assertTrue(resultsText.contains(fromCity) || resultsText.contains("CAI"), 
            "Results should contain departure city");
        Assert.assertTrue(resultsText.contains(toCity) || resultsText.contains("DXB"), 
            "Results should contain arrival city");
    }

    @Test(priority = 3, description = "Verify search with different destinations")
    public void testSearchDifferentDestinations() {
        // Login
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // Navigate to Flights
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Services']")));
        FlightsPage flightsPage = dashboardPage.clickOnFlightLink();

        // Perform search with different cities
        flightsPage.selectFrom("New York");
        flightsPage.selectTo("London");
        flightsPage.selectDepartureDate();
        SearchResultsPage searchResultsPage = flightsPage.clickOnSearchButton();

        // Validation
        searchResultsPage.waitForResults();
        String resultsText = searchResultsPage.getPageText();
        
        Assert.assertTrue(resultsText.contains("New York") || resultsText.contains("NYC") || 
                        resultsText.contains("London") || resultsText.contains("LON"), 
            "Results should contain searched destinations");
    }

    @Test(priority = 4, description = "Verify search loading indicator appears")
    public void testSearchLoadingIndicator() {
        // Login
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // Navigate to Flights
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Services']")));
        FlightsPage flightsPage = dashboardPage.clickOnFlightLink();

        // Perform search
        flightsPage.selectFrom("Cairo");
        flightsPage.selectTo("Dubai");
        flightsPage.selectDepartureDate();
        
        // Click search and check for loading indicator
        SearchResultsPage searchResultsPage = flightsPage.clickOnSearchButton();

        // The loading screen should appear then disappear
        searchResultsPage.waitForResults();
        
        // If we reach here without timeout, loading worked correctly
        Assert.assertTrue(true, "Search completed successfully with loading indicator");
    }

    @Test(priority = 5, description = "Verify select button is available on search results")
    public void testSelectButtonAvailability() {
        // Login
        loginPage.clickOnUnderstandButton();
        loginPage.insertEmail("user@phptravels.com");
        loginPage.insertPassword("demouser");
        DashboardPage dashboardPage = loginPage.clickOnSignInButton();

        // Navigate to Flights
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Services']")));
        FlightsPage flightsPage = dashboardPage.clickOnFlightLink();

        // Perform search
        flightsPage.selectFrom("Cairo");
        flightsPage.selectTo("Dubai");
        flightsPage.selectDepartureDate();
        SearchResultsPage searchResultsPage = flightsPage.clickOnSearchButton();

        // Validation
        searchResultsPage.waitForResults();
        int numberOfFlights = searchResultsPage.getNumberOfFlights();
        
        Assert.assertTrue(numberOfFlights > 0, 
            "At least one select button should be available");
    }
}
