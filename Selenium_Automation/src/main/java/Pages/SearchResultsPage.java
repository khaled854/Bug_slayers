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

    private By selectButton=By.xpath("(//span[text()='Select'])[1]");
    private By loadingScreen=By.xpath("//h2[text()='Searching Flights']");
    public BookingPage clickOnSelectButton() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingScreen));
        wait.until(ExpectedConditions.elementToBeClickable(selectButton)).click();
        return new BookingPage(driver);
    }
}
