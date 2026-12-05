package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class CustomerPage {
    private WebDriver driver;
    private WebDriverWait wait;

   
    private By loginButton = By.xpath("//a[contains(@href, 'login')]");
    private By emailField = By.name("email");
    private By passwordField = By.name("password");
    private By loginSubmitButton = By.xpath("//button[@type='submit']");
    private By accountDropdown = By.xpath("//a[contains(@class, 'dropdown-toggle')]//strong");
    private By myTripsLink = By.xpath("//a[contains(@href, 'bookings')]");
    private By loginErrorMessage = By.xpath("//div[contains(@class, 'alert-danger')]");

  
    private By bookingsList = By.xpath("//div[contains(@class, 'booking-item')]");
    private By bookingReference = By.xpath("//strong[contains(text(), 'Booking Reference')]/following-sibling::span");
    private By bookingStatus = By.xpath("//span[contains(@class, 'badge')]");
    private By bookingFlightDetails = By.xpath("//div[contains(@class, 'flight-details')]");
    private By bookingPassengerName = By.xpath("//div[contains(@class, 'passenger-name')]");
    private By bookingTotalPrice = By.xpath("//div[contains(@class, 'total-price')]");
    private By noBookingsMessage = By.xpath("//p[contains(text(), 'No bookings found')]");

    
    public CustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

   
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    
    public void enterEmail(String email) {
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    
    public void enterPassword(String password) {
        WebElement passwordInput = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    
    public void clickLoginSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(loginSubmitButton)).click();
    }

    
    public void loginWithCredentials(String email, String password) {
        clickLoginButton();
        enterEmail(email);
        enterPassword(password);
        clickLoginSubmit();
    }

    
    public boolean isUserLoggedIn() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(accountDropdown));
            return driver.findElement(accountDropdown).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    
    public String getLoggedInUserName() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(accountDropdown));
        return driver.findElement(accountDropdown).getText();
    }

    
    public boolean isLoginErrorDisplayed() {
        try {
            return driver.findElement(loginErrorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    
    public String getLoginErrorMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginErrorMessage));
        return driver.findElement(loginErrorMessage).getText();
    }

    
    public void navigateToMyTrips() {
        wait.until(ExpectedConditions.elementToBeClickable(accountDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(myTripsLink)).click();
    }

    
    public boolean areBookingsDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(bookingsList));
            List<WebElement> bookings = driver.findElements(bookingsList);
            return bookings.size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    
    public int getNumberOfBookings() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(bookingsList));
            return driver.findElements(bookingsList).size();
        } catch (Exception e) {
            return 0;
        }
    }

    
    public String getBookingReference() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bookingReference));
        return driver.findElement(bookingReference).getText();
    }

    
    public String getBookingStatus() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bookingStatus));
        return driver.findElement(bookingStatus).getText();
    }

    
    public boolean isFlightDetailsDisplayed() {
        try {
            return driver.findElement(bookingFlightDetails).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    
    public String getBookingPassengerName() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bookingPassengerName));
        return driver.findElement(bookingPassengerName).getText();
    }

    
    public String getBookingTotalPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(bookingTotalPrice));
        return driver.findElement(bookingTotalPrice).getText();
    }

    
    public boolean isNoBookingsMessageDisplayed() {
        try {
            return driver.findElement(noBookingsMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    
    public boolean verifyBookingWithReference(String expectedReference) {
        try {
            String actualReference = getBookingReference();
            return actualReference.contains(expectedReference);
        } catch (Exception e) {
            return false;
        }
    }

    
    public void waitForBookingsPageToLoad() {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.visibilityOfElementLocated(bookingsList),
            ExpectedConditions.visibilityOfElementLocated(noBookingsMessage)
        ));
    }
}

