package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitHelper;

/**
 * HomePage - Page Object for main landing page
 * Contains all elements and actions for home page
 */
public class HomePage {
    private WebDriver driver;
    private WaitHelper waitHelper;

    // ============ LOCATORS ============
    
    // Logo
    @FindBy(css = "a.logo img")
    private WebElement logo;

    // Account Menu
    @FindBy(xpath = "//a[contains(@class,'dropdown-toggle') and contains(@class,'waves-effect')]")
    private WebElement accountDropdown;

    @FindBy(xpath = "//a[contains(text(),'Login')]")
    private WebElement loginLink;

    @FindBy(xpath = "//a[contains(text(),'Sign Up')]")
    private WebElement signUpLink;

    // Currency Dropdown
    @FindBy(id = "currency")
    private WebElement currencyDropdown;

    // Language Dropdown  
    @FindBy(id = "language")
    private WebElement languageDropdown;

    // Navigation Tabs
    @FindBy(linkText = "Hotels")
    private WebElement hotelsTab;

    @FindBy(linkText = "Flights")
    private WebElement flightsTab;

    @FindBy(linkText = "Tours")
    private WebElement toursTab;

    @FindBy(linkText = "Cars")
    private WebElement carsTab;

    // Footer Links (sample)
    @FindBy(linkText = "About Us")
    private WebElement aboutUsLink;

    @FindBy(linkText = "Contact")
    private WebElement contactLink;

    // ============ CONSTRUCTOR ============
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
        PageFactory.initElements(driver, this);
    }

    // ============ METHODS ============

    /**
     * Check if logo is displayed (page loaded)
     */
    public boolean isLogoDisplayed() {
        try {
            waitHelper.waitForElementVisible(logo);
            return logo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Click on Account dropdown to show login/signup
     */
    public void clickAccountDropdown() {
        waitHelper.waitForElementClickable(accountDropdown);
        accountDropdown.click();
        System.out.println("✅ Clicked account dropdown");
    }

    /**
     * Click Login link
     */
    public void clickLogin() {
        clickAccountDropdown();
        waitHelper.waitForElementClickable(loginLink);
        loginLink.click();
        System.out.println("✅ Clicked Login link");
    }

    /**
     * Click Sign Up link
     */
    public void clickSignUp() {
        clickAccountDropdown();
        waitHelper.waitForElementClickable(signUpLink);
        signUpLink.click();
        System.out.println("✅ Clicked Sign Up link");
    }

    /**
     * Select currency from dropdown
     */
    public void selectCurrency(String currency) {
        waitHelper.waitForElementClickable(currencyDropdown);
        currencyDropdown.click();
        // Add logic to select specific currency
        System.out.println("✅ Clicked currency dropdown");
    }

    /**
     * Select language from dropdown
     */
    public void selectLanguage(String language) {
        waitHelper.waitForElementClickable(languageDropdown);
        languageDropdown.click();
        // Add logic to select specific language
        System.out.println("✅ Clicked language dropdown");
    }

    /**
     * Check if navigation tabs are visible
     */
    public boolean areNavigationTabsVisible() {
        try {
            return hotelsTab.isDisplayed() && 
                   flightsTab.isDisplayed() && 
                   toursTab.isDisplayed() && 
                   carsTab.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click Hotels tab
     */
    public void clickHotelsTab() {
        waitHelper.waitForElementClickable(hotelsTab);
        hotelsTab.click();
        System.out.println("✅ Clicked Hotels tab");
    }

    /**
     * Click Flights tab
     */
    public void clickFlightsTab() {
        waitHelper.waitForElementClickable(flightsTab);
        flightsTab.click();
        System.out.println("✅ Clicked Flights tab");
    }

    /**
     * Click on footer link
     */
    public void clickAboutUs() {
        waitHelper.waitForElementClickable(aboutUsLink);
        aboutUsLink.click();
        System.out.println("✅ Clicked About Us link");
    }

    /**
     * Verify home page is loaded
     */
    public boolean isHomePageLoaded() {
        return isLogoDisplayed() && areNavigationTabsVisible();
    }
}
