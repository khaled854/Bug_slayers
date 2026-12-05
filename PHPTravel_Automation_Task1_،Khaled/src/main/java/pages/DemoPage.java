package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitHelper;
import java.time.Duration;

/**
 * DemoPage - Page Object for Demo Access Form
 * URL: https://phptravels.com/demo
 * FIXED: Added captcha solving, country/phone fields, proper validation
 */
public class DemoPage {
    private WebDriver driver;
    private WaitHelper waitHelper;
    private WebDriverWait wait;

    // ============ LOCATORS ============
    
    @FindBy(name = "first_name")
    private WebElement firstNameField;

    @FindBy(name = "last_name")
    private WebElement lastNameField;

    @FindBy(name = "business_name")
    private WebElement businessNameField;

    @FindBy(name = "email")
    private WebElement emailField;

    // Country dropdown
    @FindBy(name = "country")
    private WebElement countryDropdown;

    // WhatsApp number
    @FindBy(xpath = "//input[contains(@placeholder,'WhatsApp') or contains(@name,'whatsapp') or contains(@name,'phone')]")
    private WebElement whatsappField;

    // Math captcha elements
    @FindBy(xpath = "//span[@id='numb1']")
    private WebElement captchaNum1;

    @FindBy(xpath = "//span[@id='numb2']")
    private WebElement captchaNum2;

    @FindBy(name = "result")
    private WebElement captchaResultField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitButton;

    // Success message
    @FindBy(xpath = "//h2[contains(text(),'demo access is ready')] | //h2[contains(text(),'Your demo')] | //div[contains(@class,'success')]")
    private WebElement successMessage;

    // Error messages
    @FindBy(xpath = "//div[contains(@class,'alert-danger')] | //span[contains(@class,'error')] | //div[contains(@class,'invalid-feedback')]")
    private WebElement errorMessage;

    // Demo credentials section (after success)
    @FindBy(xpath = "//strong[contains(text(),'Admin')] | //div[contains(@class,'credentials')]")
    private WebElement adminLoginSection;

    // ============ CONSTRUCTOR ============
    public DemoPage(WebDriver driver) {
        this.driver = driver;
        this.waitHelper = new WaitHelper(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    // ============ METHODS ============

    /**
     * Enter first name
     */
    public void enterFirstName(String firstName) {
        waitHelper.waitForElementVisible(firstNameField);
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
        System.out.println("✅ Entered first name: " + firstName);
    }

    /**
     * Enter last name
     */
    public void enterLastName(String lastName) {
        waitHelper.waitForElementVisible(lastNameField);
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
        System.out.println("✅ Entered last name: " + lastName);
    }

    /**
     * Enter business name
     */
    public void enterBusinessName(String businessName) {
        waitHelper.waitForElementVisible(businessNameField);
        businessNameField.clear();
        businessNameField.sendKeys(businessName);
        System.out.println("✅ Entered business name: " + businessName);
    }

    /**
     * Enter email
     */
    public void enterEmail(String email) {
        waitHelper.waitForElementVisible(emailField);
        emailField.clear();
        emailField.sendKeys(email);
        System.out.println("✅ Entered email: " + email);
    }

    /**
     * Select country
     * FIXED: Now actually selects a country
     */
    public void selectCountry(String country) {
        try {
            waitHelper.waitForElementVisible(countryDropdown);
            Select select = new Select(countryDropdown);
            select.selectByVisibleText(country);
            System.out.println("✅ Selected country: " + country);
        } catch (Exception e) {
            System.out.println("⚠️ Could not select country: " + e.getMessage());
        }
    }

    /**
     * Enter WhatsApp number
     * FIXED: Now fills the phone field
     */
    public void enterWhatsApp(String phone) {
        try {
            waitHelper.waitForElementVisible(whatsappField);
            whatsappField.clear();
            whatsappField.sendKeys(phone);
            System.out.println("✅ Entered WhatsApp: " + phone);
        } catch (Exception e) {
            System.out.println("⚠️ WhatsApp field not found or not required");
        }
    }

    /**
     * Solve math captcha
     * FIXED: Now actually reads and solves the captcha!
     */
    public void solveCaptcha() {
        try {
            waitHelper.waitForElementVisible(captchaNum1);
            waitHelper.waitForElementVisible(captchaNum2);
            
            // Read the two numbers
            String num1Text = captchaNum1.getText().trim();
            String num2Text = captchaNum2.getText().trim();
            
            int number1 = Integer.parseInt(num1Text);
            int number2 = Integer.parseInt(num2Text);
            int result = number1 + number2;
            
            System.out.println("🧮 Solving captcha: " + number1 + " + " + number2 + " = " + result);
            
            // Enter the result
            waitHelper.waitForElementVisible(captchaResultField);
            captchaResultField.clear();
            captchaResultField.sendKeys(String.valueOf(result));
            
            System.out.println("✅ Captcha solved: " + result);
            
        } catch (Exception e) {
            System.out.println("⚠️ Could not solve captcha: " + e.getMessage());
            System.out.println("   Captcha might not be present or format changed");
        }
    }

    /**
     * Click submit button
     */
    public void clickSubmit() {
        waitHelper.waitForElementClickable(submitButton);
        submitButton.click();
        System.out.println("✅ Clicked Submit button");
        
        // Wait for either success or error
        try {
            wait.until(driver -> 
                isSuccessMessageDisplayed() || isErrorMessageDisplayed()
            );
        } catch (Exception e) {
            System.out.println("⚠️ Waiting for form response...");
        }
    }

    /**
     * Fill complete demo form with ALL fields including captcha
     * FIXED: Now fills country, phone, and solves captcha
     */
    public void fillDemoForm(String firstName, String lastName, String businessName, String email) {
        System.out.println("📝 Filling demo access form with all fields...");
        
        enterFirstName(firstName);
        enterLastName(lastName);
        enterBusinessName(businessName);
        enterEmail(email);
        
        // Select country (Egypt as default)
        selectCountry("Egypt");
        
        // Enter phone (use a sample number)
        enterWhatsApp("+201234567890");
        
        // Solve captcha
        solveCaptcha();
        
        // Submit
        clickSubmit();
        
        System.out.println("📝 Form submitted - waiting for response...");
    }

    /**
     * Fill form with custom country and phone
     */
    public void fillDemoFormComplete(String firstName, String lastName, String businessName, 
                                     String email, String country, String phone) {
        System.out.println("📝 Filling complete demo form...");
        
        enterFirstName(firstName);
        enterLastName(lastName);
        enterBusinessName(businessName);
        enterEmail(email);
        selectCountry(country);
        enterWhatsApp(phone);
        solveCaptcha();
        clickSubmit();
    }

    /**
     * Check if success message is displayed
     * FIXED: Explicit wait
     */
    public boolean isSuccessMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(successMessage));
            return successMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if error message is displayed
     * FIXED: Actual check for error element
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get error message text
     * FIXED: Returns actual error for assertion
     */
    public String getErrorMessage() {
        try {
            if (isErrorMessageDisplayed()) {
                String text = errorMessage.getText().trim();
                System.out.println("⚠️ Form error: " + text);
                return text;
            }
            return "";
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Check if demo credentials are displayed
     */
    public boolean areDemoCredentialsDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(adminLoginSection));
            return adminLoginSection.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Wait for validation error
     * FIXED: Explicit wait for error
     */
    public boolean waitForValidationError() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Check if form submission failed
     * FIXED: Checks we're still on form page AND has error
     */
    public boolean isFormSubmissionFailed() {
        // Wait for error to appear
        waitForValidationError();
        
        boolean hasError = isErrorMessageDisplayed();
        boolean onFormPage = driver.getCurrentUrl().contains("/demo");
        
        System.out.println("🔍 Form validation check:");
        System.out.println("   - Error visible: " + hasError);
        System.out.println("   - Still on form: " + onFormPage);
        
        return hasError && onFormPage;
    }

    /**
     * Check if on form page
     */
    public boolean isOnFormPage() {
        return driver.getCurrentUrl().contains("/demo");
    }

    /**
     * Check if required field validation works
     * FIXED: Actually validates the field is required
     */
    public boolean isFieldRequired(WebElement field) {
        try {
            String required = field.getAttribute("required");
            return required != null;
        } catch (Exception e) {
            return false;
        }
    }
}
