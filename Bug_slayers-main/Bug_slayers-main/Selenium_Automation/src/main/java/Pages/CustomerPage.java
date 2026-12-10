package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CustomerPage {
    WebDriver driver;
    WebDriverWait wait;

    public CustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // ===== Locators =====
    private By customerNameField = By.id("customer_name");
    private By emailField = By.id("customer_email");
    private By phoneField = By.id("customer_phone");
    private By addressField = By.id("customer_address");
    private By cityField = By.id("customer_city");
    private By countryDropdown = By.id("customer_country");
    private By zipCodeField = By.id("customer_zip");
    private By saveButton = By.xpath("//button[contains(text(),'Save')]");
    private By updateButton = By.xpath("//button[contains(text(),'Update')]");
    private By successMessage = By.xpath("//*[contains(@class,'alert-success')]");
    private By profileImage = By.xpath("//img[@class='profile-picture']");

    // ===== Actions =====
    public void enterCustomerName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(customerNameField));
        driver.findElement(customerNameField).clear();
        driver.findElement(customerNameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPhone(String phone) {
        driver.findElement(phoneField).clear();
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void enterAddress(String address) {
        driver.findElement(addressField).clear();
        driver.findElement(addressField).sendKeys(address);
    }

    public void enterCity(String city) {
        driver.findElement(cityField).clear();
        driver.findElement(cityField).sendKeys(city);
    }

    public void selectCountry(String country) {
        WebElement dropdown = driver.findElement(countryDropdown);
        dropdown.click();
        
        By countryOption = By.xpath("//option[text()='" + country + "']");
        driver.findElement(countryOption).click();
    }

    public void enterZipCode(String zip) {
        driver.findElement(zipCodeField).clear();
        driver.findElement(zipCodeField).sendKeys(zip);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        driver.findElement(saveButton).click();
    }

    public void clickUpdate() {
        wait.until(ExpectedConditions.elementToBeClickable(updateButton));
        driver.findElement(updateButton).click();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return driver.findElement(successMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
        return driver.findElement(successMessage).getText();
    }

    public String getCustomerName() {
        return driver.findElement(customerNameField).getAttribute("value");
    }

    public String getEmail() {
        return driver.findElement(emailField).getAttribute("value");
    }

    public boolean isProfileImageDisplayed() {
        try {
            return driver.findElement(profileImage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
