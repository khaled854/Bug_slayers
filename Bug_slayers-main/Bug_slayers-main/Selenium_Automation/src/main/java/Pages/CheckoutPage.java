package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // ===== Locators =====
    private By payNowButton = By.xpath("//button[contains(text(),'Pay Now')]");
    private By confirmBookingButton = By.xpath("//button[contains(text(),'Confirm Booking')]");
    private By paymentMethodDropdown = By.id("payment_method");
    private By cardNumberField = By.id("card_number");
    private By cardHolderNameField = By.id("card_holder_name");
    private By expiryDateField = By.id("expiry_date");
    private By cvvField = By.id("cvv");
    private By bookingConfirmationMessage = By.xpath("//*[contains(text(),'Booking Confirmed')]");
    private By totalPriceLabel = By.xpath("//*[contains(@class,'total-price')]");

    // ===== Helper Methods =====
    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    // ===== Actions =====
    public void selectPaymentMethod(String method) {
        wait.until(ExpectedConditions.elementToBeClickable(paymentMethodDropdown));
        WebElement dropdown = driver.findElement(paymentMethodDropdown);
        dropdown.click();
        
        By methodOption = By.xpath("//option[text()='" + method + "']");
        driver.findElement(methodOption).click();
    }

    public void enterCardDetails(String cardNumber, String holderName, String expiry, String cvv) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cardNumberField));
        
        driver.findElement(cardNumberField).sendKeys(cardNumber);
        driver.findElement(cardHolderNameField).sendKeys(holderName);
        driver.findElement(expiryDateField).sendKeys(expiry);
        driver.findElement(cvvField).sendKeys(cvv);
    }

    public void clickConfirmBooking() {
        WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmBookingButton));
        jsClick(confirmBtn);
    }

    public void clickPayNow() {
        WebElement payBtn = wait.until(ExpectedConditions.elementToBeClickable(payNowButton));
        jsClick(payBtn);
    }

    public boolean isBookingConfirmed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(bookingConfirmationMessage));
            return driver.findElement(bookingConfirmationMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTotalPrice() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(totalPriceLabel));
        return driver.findElement(totalPriceLabel).getText();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
