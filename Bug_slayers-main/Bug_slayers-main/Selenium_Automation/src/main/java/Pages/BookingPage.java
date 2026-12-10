package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BookingPage {
    WebDriver driver;
    WebDriverWait wait;

    public BookingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    // ===== Locators =====
    private By nextButton1 = By.xpath("(//button[text()='Next '])[1]");
    private By nextButton2 = By.xpath("(//button[text()='Next '])[2]");
    private By nextButton3 = By.xpath("(//button[text()='Next '])[3]");
    private By nextButton4 = By.xpath("(//button[text()='Next '])[4]");

    private By nationality = By.cssSelector("#pax-card-adult_0 input[placeholder='Select Nationality']");
    private By passportNumber = By.cssSelector("#pax-card-adult_0 input[placeholder='e.g. A12345678']");

    private By dateOfBirth = By.xpath("(//button[@data-pop-trigger and .//span[text()='Year']])[1]");
    private By passportExpiry = By.xpath("(//button[@data-pop-trigger and .//span[text()='Year']])[2]");

    // ===== Helpers =====
    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    private void clickNext(By locator) {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        jsClick(btn);
    }

    private void clickVisibleButton(By locator) {
        wait.until(d -> {
            List<WebElement> elements = d.findElements(locator);
            for (WebElement element : elements) {
                if (element.isDisplayed() && element.isEnabled()) {
                    element.click();
                    return true;
                }
            }
            return false;
        });
    }

    private void selectDate(By dateLocator, String year, String month, String day) {
        wait.until(ExpectedConditions.elementToBeClickable(dateLocator)).click();

        clickVisibleButton(By.xpath("//button[normalize-space()='" + year + "']"));
        clickVisibleButton(By.xpath("//button[contains(normalize-space(.),'" + month + "')]"));
        clickVisibleButton(By.xpath("//button[normalize-space()='" + day + "']"));
    }

    // ===== Actions =====
    public void clickOnNextButton1() { clickNext(nextButton1); }
    public void clickOnNextButton2() { clickNext(nextButton2); }
    public void clickOnNextButton3() { clickNext(nextButton3); }
    public void clickOnNextButton4() { clickNext(nextButton4); }

    public void setDateOfBirth(String year, String month, String day) {
        selectDate(dateOfBirth, year, month, day);
    }

    public void setNationality(String country) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(nationality));
        field.click();
        field.sendKeys(country);

        By countryOption = By.xpath("//button[.//span[normalize-space()='" + country + "']]");
        clickVisibleButton(countryOption);
    }

    public void setPassportNumber(String passport) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(passportNumber));
        field.clear();
        field.sendKeys(passport);
    }

    public void setPassportExpiry(String year, String month, String day) {
        selectDate(passportExpiry, year, month, day);
    }
}