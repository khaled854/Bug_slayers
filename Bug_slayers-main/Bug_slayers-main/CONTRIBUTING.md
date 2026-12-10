# Contributing to Bug Slayers - PHPTRAVELS Testing Project

Thank you for your interest in contributing to this project! This document provides guidelines and best practices for team members.

## 🤝 How to Contribute

### 1. Code Contributions

#### Adding New Test Cases

**Step 1: Identify the test module**
- Flight tests → `src/test/java/Flight/`
- Passenger tests → `src/test/java/Passenger/`
- Customer tests → `src/test/java/Customer/`
- Payment tests → `src/test/java/Payment/`
- Search tests → `src/test/java/Search/`

**Step 2: Create or update the test class**
```java
package Flight;

import Base.baseTest;
import Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightTests extends baseTest {
    
    @Test(priority = 1, description = "Verify flight search with valid data")
    public void testValidFlightSearch() {
        // Test implementation
    }
}
```

**Step 3: Add test to testng.xml**
```xml
<test name="Your Test Name">
    <classes>
        <class name="YourPackage.YourTestClass"/>
    </classes>
</test>
```

#### Adding New Page Objects

**Step 1: Create page class in `src/main/java/Pages/`**
```java
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class YourPage {
    WebDriver driver;
    
    // Constructor
    public YourPage(WebDriver driver) {
        this.driver = driver;
    }
    
    // Locators
    private By elementLocator = By.id("elementId");
    
    // Actions
    public void performAction() {
        driver.findElement(elementLocator).click();
    }
}
```

### 2. Code Standards

#### Naming Conventions
- **Classes**: PascalCase (e.g., `LoginPage`, `FlightTests`)
- **Methods**: camelCase (e.g., `clickLoginButton`, `verifyPageTitle`)
- **Variables**: camelCase (e.g., `emailField`, `submitButton`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `MAX_WAIT_TIME`)
- **Packages**: lowercase (e.g., `base`, `pages`)

#### Test Method Structure
```java
@Test(priority = 1, description = "Clear description of what test does")
public void testMethodName() {
    // 1. Setup / Arrange
    // Prepare test data and preconditions
    
    // 2. Action / Act
    // Perform the test action
    
    // 3. Assertion / Assert
    // Verify expected results
    Assert.assertTrue(condition, "Failure message");
}
```

#### Page Object Structure
```java
public class PageName {
    WebDriver driver;
    WebDriverWait wait;
    
    // Constructor
    public PageName(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    // ===== Locators =====
    private By element = By.id("id");
    
    // ===== Helper Methods =====
    private void helperMethod() {
        // Private helper logic
    }
    
    // ===== Public Actions =====
    public void publicAction() {
        // Public methods that tests will call
    }
    
    public ReturnPageType actionReturningPage() {
        // Return next page object
        return new ReturnPageType(driver);
    }
}
```

### 3. Best Practices

#### ✅ DO:
- Write clear, descriptive test names
- Use explicit waits instead of Thread.sleep()
- Follow Page Object Model pattern
- Add meaningful assertions with custom messages
- Handle exceptions appropriately
- Document complex logic with comments
- Use TestNG priorities for test execution order
- Keep tests independent (each test should run standalone)

#### ❌ DON'T:
- Use hardcoded waits (Thread.sleep)
- Write long, complex test methods (break them down)
- Use implicit waits (we use explicit waits)
- Share state between tests
- Hardcode test data (use config.properties or data providers)
- Commit commented-out code
- Leave debugging statements (System.out.println)

### 4. Git Workflow

#### Branch Naming
```
feature/test-name        # New test cases
bugfix/issue-description # Bug fixes
enhancement/description  # Code improvements
docs/description         # Documentation updates
```

#### Commit Messages
```
feat: Add flight booking validation test
fix: Correct wait condition in LoginPage
docs: Update setup guide with Maven instructions
refactor: Improve BookingPage locator strategy
test: Add negative test cases for search
```

#### Pull Request Process
1. Create a feature branch from `main`
2. Make your changes
3. Test locally (run `mvn test`)
4. Commit with clear message
5. Push to your branch
6. Create Pull Request with description
7. Wait for review and address feedback

### 5. Testing Your Changes

Before submitting:
```bash
# Run all tests
mvn clean test

# Run specific test
mvn test -Dtest=YourTestClass

# Check code compiles
mvn clean compile
```

### 6. Documentation

When adding new features:
- Update README.md if needed
- Add comments for complex logic
- Update SETUP_GUIDE.md for new dependencies
- Document any configuration changes

### 7. Manual Testing Documentation

#### Adding Test Cases
Update: `PHPTRAVELS_Test_Cases_and_Bug_Reports_Final.xlsx`

Required fields:
- Test Case ID
- Test Scenario
- Test Steps
- Expected Result
- Actual Result
- Status (Pass/Fail)
- Priority (High/Medium/Low)
- Assigned To

#### Reporting Bugs
Include:
- Clear bug title
- Steps to reproduce
- Expected vs Actual behavior
- Screenshots/Videos
- Environment details
- Severity level

### 8. API Testing

When adding API tests:
1. Create Postman collection
2. Export as JSON
3. Add to `API_TESTING/` folder
4. Document test cases in Excel
5. Include sample requests/responses

### 9. Code Review Checklist

Before requesting review:
- [ ] Code follows naming conventions
- [ ] All tests pass locally
- [ ] No hardcoded values (use config)
- [ ] Proper exception handling
- [ ] Comments added for complex logic
- [ ] No debugging statements left
- [ ] Page objects updated if needed
- [ ] testng.xml updated if needed
- [ ] Documentation updated

### 10. Getting Help

If you need help:
1. Check existing documentation
2. Review similar test cases
3. Ask team members
4. Create an issue with detailed description

## 📞 Contact

- **Team Lead**: [Your Name]
- **QA Team**: Bug Slayers
- **Project**: PHPTRAVELS Testing

## 🙏 Thank You!

Your contributions make this project better. We appreciate your effort!

---

**Happy Testing! 🚀**
