package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class DashboardPage {
    WebDriver driver;
    public DashboardPage(WebDriver driver) {
        this.driver=driver;
    }

    private By serviceButton=By.xpath("//span[text()='Services']");
    public By flightLink=By.xpath("//span[text()='Flights']");
    public void clickOnServiceButton(){
        driver.findElement(serviceButton).click();
    }
    public FlightsPage clickOnFlightLink(){
        Actions actions=new Actions(driver);
        actions.moveToElement(driver.findElement(serviceButton)).perform();
        driver.findElement(flightLink).click();
        return new FlightsPage(driver);
    }


}
