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
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ✅ FIX #1: Wait for "Locating you..." to disappear
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locating));
            System.out.println("✅ Location detection completed");
        } catch (Exception e) {
            System.out.println("ℹ️ No location detection to wait for");
        }

        // ✅ FIX #2: Wait for and click the From box (using multiple strategies)
        WebElement box = null;
        try {
            box = wait.until(ExpectedConditions.elementToBeClickable(fromBox));
            System.out.println("✅ From box found with XPath");
        } catch (Exception e) {
            System.out.println("⚠️ From box not found with XPath, trying alternatives...");
            
            // Fallback: Try by text
            try {
                By fromBoxAlt = By.xpath("//input[@placeholder='Where from?' or @placeholder='From' or contains(@placeholder,'from')]");
                box = wait.until(ExpectedConditions.elementToBeClickable(fromBoxAlt));
                System.out.println("✅ From box found with placeholder");
            } catch (Exception e2) {
                // Last resort: Print page source preview for debugging
                System.out.println("❌ ERROR: Cannot find From box with any locator");
                System.out.println("🔍 Current URL: " + driver.getCurrentUrl());
                System.out.println("🔍 Page Title: " + driver.getTitle());
                throw new RuntimeException("From box not found on flights page");
            }
        }

        // Click the box
        jsClick(box);
        System.out.println("✅ From box clicked");

        // ✅ FIX #3: Wait for input field with fallback strategies
        WebElement input = null;
        try {
            input = wait.until(ExpectedConditions.visibilityOfElementLocated(fromInput));
            System.out.println("✅ From input field found with ID: fl_from_input");
        } catch (Exception e) {
            System.out.println("⚠️ From input not found with ID, trying alternatives...");
            
            // Fallback strategies
            By[] inputAlternatives = {
                By.name("from"),
                By.xpath("//input[@type='text' and (contains(@placeholder,'from') or contains(@placeholder,'From'))]"),
                By.cssSelector("input[placeholder*='from' i]"),
                By.xpath("//input[@aria-label='From' or @aria-label='Departure']")
            };
            
            for (By locator : inputAlternatives) {
                try {
                    input = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                    System.out.println("✅ From input found with alternative locator: " + locator);
                    break;
                } catch (Exception e2) {
                    continue;
                }
            }
            
            if (input == null) {
                System.out.println("❌ ERROR: Cannot find From input field");
                throw new RuntimeException("From input field not found");
            }
        }

        // Enter the city
        input.clear();
        input.sendKeys(city);
        System.out.println("✅ Entered city: " + city);

        // ✅ FIX #4: Wait for suggestion to appear
        WebElement suggestion = wait.until(ExpectedConditions.elementToBeClickable(firstSuggestion(city)));
        jsClick(suggestion);
        System.out.println("✅ Selected suggestion for: " + city);
    }

    public void selectTo(String city) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ✅ FIX #1: Wait for and click the To box
        WebElement box = null;
        try {
            box = wait.until(ExpectedConditions.elementToBeClickable(arrivalToBox));
            System.out.println("✅ To box found");
        } catch (Exception e) {
            System.out.println("⚠️ To box not found with XPath, trying alternatives...");
            
            By toBoxAlt = By.xpath("//input[@placeholder='Where to?' or @placeholder='To' or contains(@placeholder,'to')]");
            box = wait.until(ExpectedConditions.elementToBeClickable(toBoxAlt));
            System.out.println("✅ To box found with placeholder");
        }

        jsClick(box);
        System.out.println("✅ To box clicked");

        // ✅ FIX #2: Wait for input field with fallback
        WebElement input = null;
        try {
            input = wait.until(ExpectedConditions.visibilityOfElementLocated(toInput));
            System.out.println("✅ To input field found with ID: fl_to_input");
        } catch (Exception e) {
            System.out.println("⚠️ To input not found with ID, trying alternatives...");
            
            By[] inputAlternatives = {
                By.name("to"),
                By.xpath("//input[@type='text' and (contains(@placeholder,'to') or contains(@placeholder,'To'))]"),
                By.cssSelector("input[placeholder*='to' i]"),
                By.xpath("//input[@aria-label='To' or @aria-label='Arrival']")
            };
            
            for (By locator : inputAlternatives) {
                try {
                    input = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                    System.out.println("✅ To input found with alternative locator");
                    break;
                } catch (Exception e2) {
                    continue;
                }
            }
            
            if (input == null) {
                throw new RuntimeException("To input field not found");
            }
        }

        input.clear();
        input.sendKeys(city);
        System.out.println("✅ Entered city: " + city);

        WebElement suggestion = wait.until(ExpectedConditions.elementToBeClickable(firstSuggestion(city)));
        jsClick(suggestion);
        System.out.println("✅ Selected suggestion for: " + city);
    }

    // بتختار تاريخ بعد 7 أيام من النهارده تلقائي
    public void selectDepartureDate() {
        String day = String.valueOf(java.time.LocalDate.now().plusDays(7).getDayOfMonth());
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ✅ FIX #1: Wait for any overlays to disappear first
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(datepickerOverlay));
            System.out.println("✅ Datepicker overlay cleared");
        } catch (Exception e) {
            System.out.println("ℹ️ No overlay to wait for");
        }

        // ✅ FIX #2: Wait for date field and use JavaScript click to avoid interception
        WebElement dateField = wait.until(ExpectedConditions.presenceOfElementLocated(flightsDepartureDate));
        
        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", dateField);
        
        // Small wait after scroll
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Use JavaScript click to avoid interception
        jsClick(dateField);
        System.out.println("✅ Date field clicked");

        // ✅ FIX #3: Wait for datepicker to appear before selecting date
        try {
            Thread.sleep(1000); // Give datepicker time to fully render
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Select the date
        WebElement date = wait.until(ExpectedConditions.presenceOfElementLocated(dayLocator(day)));
        jsClick(date);
        System.out.println("✅ Date selected: " + day);

        // ✅ FIX #4: Wait for datepicker to close
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(datepickerOverlay));
            System.out.println("✅ Datepicker closed");
        } catch (Exception e) {
            System.out.println("ℹ️ Datepicker overlay still present or already gone");
        }
    }

    public SearchResultsPage clickOnSearchButton() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        // ✅ FIX: Scroll to button and use JavaScript click if needed
        WebElement searchBtn = wait.until(ExpectedConditions.presenceOfElementLocated(searchButton));
        
        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", searchBtn);
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Try normal click first
        try {
            searchBtn.click();
            System.out.println("✅ Search button clicked (normal)");
        } catch (Exception e) {
            // Fallback to JavaScript click
            jsClick(searchBtn);
            System.out.println("✅ Search button clicked (JavaScript)");
        }

        // Wait for loading screen to appear and disappear
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loadingScreen));
            System.out.println("✅ Loading screen appeared");
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingScreen));
            System.out.println("✅ Loading completed");
        } catch (Exception e) {
            System.out.println("ℹ️ Loading screen not detected or already gone");
        }

        return new SearchResultsPage(driver);
    }
}