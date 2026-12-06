package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FlightSearchPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locator alternatives support common PHPTravels storefront field naming.
    private final By departureField = By.cssSelector(
        "input[name*='from' i], input[name*='origin' i], input[id*='from' i], " +
        "input[id*='origin' i], input[placeholder*='from' i], input[aria-label*='from' i]"
    );
    private final By destinationField = By.cssSelector(
        "input[name*='to' i], input[name*='destination' i], input[id*='to' i], " +
        "input[id*='destination' i], input[placeholder*='to' i], input[aria-label*='destination' i]"
    );
    private final By dateField = By.cssSelector(
        "input[type='date'], input[name*='date' i], input[id*='date' i], " +
        "input[placeholder*='date' i], input[aria-label*='date' i]"
    );
    private final By searchButton = By.xpath(
        "//button[contains(translate(normalize-space(.),'SEARCH','search'),'search')]" +
        " | //input[@type='submit' and contains(translate(@value,'SEARCH','search'),'search')]" +
        " | //a[contains(translate(normalize-space(.),'SEARCH','search'),'search')]"
    );

    public FlightSearchPage(WebDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public void open(String url) {
        driver.get(url);
        wait.until(d -> ((JavascriptExecutor) d)
                .executeScript("return document.readyState").equals("complete"));
    }

    private WebElement firstVisible(By locator, String description) {
        return wait.until(d -> {
            List<WebElement> elements = d.findElements(locator);
            for (WebElement element : elements) {
                if (element.isDisplayed() && element.isEnabled()) return element;
            }
            return null;
        });
    }

    private void enterLocation(By locator, String value, String description) {
        WebElement field = firstVisible(locator, description);
        field.click();
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        field.sendKeys(value);
        // Many travel search fields use autocomplete; ENTER accepts the highlighted match.
        try {
            Thread.sleep(700);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        field.sendKeys(Keys.ENTER);
    }

    public void enterValidSearch(String departure, String destination, LocalDate date) {
        enterLocation(departureField, departure, "departure");
        enterLocation(destinationField, destination, "destination");

        WebElement dateInput = firstVisible(dateField, "departure date");
        String formatted = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        dateInput.click();
        dateInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        dateInput.sendKeys(formatted);
        dateInput.sendKeys(Keys.TAB);
    }

    public void submitSearch() {
        WebElement button = firstVisible(searchButton, "Search button");
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", button);
        button.click();
    }

    public void submitEmptySearch() {
        WebElement button = firstVisible(searchButton, "Search button");
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", button);
        button.click();
    }

    public boolean hasRequiredFieldValidation() {
        // HTML5 required validation is valid evidence even when the browser displays
        // its own native validation bubble rather than an in-page message.
        Object invalidCount = ((JavascriptExecutor) driver).executeScript(
            "return document.querySelectorAll('form :invalid').length;");
        if (invalidCount instanceof Number && ((Number) invalidCount).intValue() > 0) {
            return true;
        }

        String pageText = driver.findElement(By.tagName("body")).getText().toLowerCase();
        return pageText.contains("required")
                || pageText.contains("please select")
                || pageText.contains("please enter")
                || pageText.contains("departure is")
                || pageText.contains("destination is");
    }

    public boolean searchOutcomeIsDisplayed(String originalUrl) {
        try {
            wait.until(d -> {
                String currentUrl = d.getCurrentUrl();
                String body = d.findElement(By.tagName("body")).getText().toLowerCase();
                boolean urlChanged = !currentUrl.equals(originalUrl);
                boolean resultsOrEmptyState =
                        body.contains("flight") && (body.contains("result")
                        || body.contains("no flight") || body.contains("no result")
                        || body.contains("available") || body.contains("price"));
                return urlChanged || resultsOrEmptyState;
            });
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
