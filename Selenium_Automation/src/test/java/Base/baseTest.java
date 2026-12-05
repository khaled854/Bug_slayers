package Base;

import Pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class baseTest {
    public WebDriver driver;
    public HomePage homePage;
    @BeforeClass
    public void setup(){
        driver=new FirefoxDriver();
        driver.manage().window().maximize();
        homePage = new HomePage(driver);
    }

    @BeforeMethod
    public void openHome(){
        driver.get("https://phptravels.com/demo");
    }
    @AfterClass
    public void closeHome(){
        driver.quit();
    }
}
