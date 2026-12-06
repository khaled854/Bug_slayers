package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FlightsPage {
    WebDriver driver;
    WebDriverWait wait;

    public FlightsPage(WebDriver driver) {
        this.driver = driver;
    }

    // ===== Locators =====
    private By fromBox = By.xpath("(//div[text()='Departure From'])[1]");
    private By fromInput = By.id("fl_from_input");
    private By arrivalToBox = By.xpath("(//div[text()='Arrival City or Airport'])[1]");
    private By toInput = By.id("fl_to_input");
    private By flightsDepartureDate = By.id("flights_departure_date");
    private By searchButton = By.xpath("//span[text()='Search']");
    private By loadingScreen = By.xpath("//*[contains(text(),'Searching Flights')]");
    private By locating = By.xpath("//div[text()='Locating you…']");
    private By datepickerOverlay = By.className("datepicker-overlay");

    // ===== Helpers =====
    private By firstSuggestion(String city) {
        return By.xpath("(//div[contains(@class,'truncate') and contains(text(),'" + city + "')])[1]");
    }

    private By dayLocator(String day) {
        return By.xpath("//*[contains(@class,'datepicker')]//*[normalize-space(text())='" + day
                + "' and not(contains(@class,'disabled'))]");
    }

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    // ===== Actions =====
    public void selectFrom(String city) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(locating));

        WebElement box = wait.until(ExpectedConditions.presenceOfElementLocated(fromBox));
        jsClick(box);

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(fromInput));
        input.sendKeys(city);

        WebElement suggestion = wait.until(ExpectedConditions.presenceOfElementLocated(firstSuggestion(city)));
        jsClick(suggestion);
    }

    public void selectTo(String city) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement box = wait.until(ExpectedConditions.presenceOfElementLocated(arrivalToBox));
        jsClick(box);

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(toInput));
        input.sendKeys(city);

        WebElement suggestion = wait.until(ExpectedConditions.presenceOfElementLocated(firstSuggestion(city)));
        jsClick(suggestion);
    }

    // بتختار تاريخ بعد 7 أيام من النهارده تلقائي
    public void selectDepartureDate() {
        String day = String.valueOf(java.time.LocalDate.now().plusDays(7).getDayOfMonth());
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(flightsDepartureDate)).click();

        WebElement date = wait.until(ExpectedConditions.presenceOfElementLocated(dayLocator(day)));
        jsClick(date);

        // استنى التقويم يتقفل
        wait.until(ExpectedConditions.invisibilityOfElementLocated(datepickerOverlay));
    }

    public SearchResultsPage clickOnSearchButton() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingScreen));

        return new SearchResultsPage(driver);
    }
}