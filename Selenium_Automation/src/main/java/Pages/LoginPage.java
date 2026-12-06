package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;
    public LoginPage(WebDriver driver){
        this.driver=driver;
    }
    private By emailBox=By.id("email");
    private By passwordBox=By.id("password");

    private By signInButton=By.xpath("//span[text()='login']");
    private By understandButton=By.id("acknowledgeDemoWarning");
    public void insertEmail(String mail){
        driver.findElement(emailBox).sendKeys(mail);
    }
    public void insertPassword(String password){
        driver.findElement(passwordBox).sendKeys(password);
    }

    public void clickOnUnderstandButton(){
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(understandButton)));
        driver.findElement(understandButton).click();
    }

    public DashboardPage clickOnSignInButton(){
        driver.findElement(signInButton).click();
        return new DashboardPage(driver);
    }

}
