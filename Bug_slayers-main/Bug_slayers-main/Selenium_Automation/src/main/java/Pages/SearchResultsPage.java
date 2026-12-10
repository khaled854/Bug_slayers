package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchResultsPage {
    WebDriver driver;
    WebDriverWait wait;
    public SearchResultsPage(WebDriver driver){
        this.driver=driver;
    }

    //Locators
    private By selectButton=By.xpath("(//span[text()='Select'])[1]");
    private By allSelectButtons=By.xpath("//span[text()='Select']");
    private By loadingScreen=By.xpath("//h2[text()='Searching Flights']");
    private By pageBody=By.tagName("body");
    private By nextButton=By.xpath("(//button[text()='Next '])[1]");

    //Actions
    public void waitForResults(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingScreen));
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectButton));
    }
    public int getNumberOfFlights(){
        return driver.findElements(allSelectButtons).size();
    }
    public String getPageText(){
        return driver.findElement(pageBody).getText();
    }
    public BookingPage clickOnSelectButton() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingScreen));
        wait.until(ExpectedConditions.elementToBeClickable(selectButton)).click();
        return new BookingPage(driver);
    }
    public boolean isBookingPageDisplayed(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(nextButton));
        return driver.findElement(nextButton).isDisplayed();
    }
}
