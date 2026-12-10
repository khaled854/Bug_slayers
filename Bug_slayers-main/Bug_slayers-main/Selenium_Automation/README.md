# PHPTRAVELS Selenium Automation Project

## 📋 Project Overview
This project contains automated tests for the PHPTRAVELS demo website using Selenium WebDriver, TestNG, and Maven.

## 🏗️ Project Structure
```
Selenium_Automation/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── Pages/              # Page Object Model classes
│   │           ├── LoginPage.java
│   │           ├── DashboardPage.java
│   │           ├── FlightsPage.java
│   │           ├── SearchResultsPage.java
│   │           ├── BookingPage.java
│   │           ├── CheckoutPage.java
│   │           └── CustomerPage.java
│   └── test/
│       ├── java/
│       │   ├── Base/               # Base test class
│       │   │   └── baseTest.java
│       │   ├── Flight/             # Flight-related tests
│       │   │   └── FlightTests.java
│       │   ├── Passenger/          # Passenger booking tests
│       │   │   └── PassengerTest.java
│       │   ├── Customer/           # Customer tests
│       │   ├── Payment/            # Payment tests
│       │   └── Search/             # Search tests
│       └── resources/
│           └── config.properties   # Configuration file
├── pom.xml                         # Maven configuration
└── testng.xml                      # TestNG suite configuration
```

## 🛠️ Technologies Used
- **Java 17**
- **Selenium WebDriver 4.51.0**
- **TestNG 7.11.0**
- **WebDriverManager 5.9.2**
- **Maven** (Build tool)

## 📦 Prerequisites
Before running the tests, ensure you have:
- Java JDK 17 or higher installed
- Maven 3.6+ installed
- Chrome browser installed
- Internet connection (for WebDriverManager to download drivers)

## ⚙️ Configuration
Edit `src/test/resources/config.properties` to customize test settings:
```properties
# Browser Configuration
headless=false              # Set to true for headless mode

# Application URLs
base.url=https://phptravels.com
login.url=https://phptravels.com/login

# Test User Credentials
test.email=user@phptravels.com
test.password=demouser

# Timeouts (in seconds)
explicit.wait=30
page.load.timeout=45
```

## 🚀 Running Tests

### 1. Install Dependencies
```bash
mvn clean install
```

### 2. Run All Tests
```bash
mvn test
```

### 3. Run Specific Test Suite
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### 4. Run Tests in Headless Mode
Edit `config.properties` and set:
```properties
headless=true
```
Then run:
```bash
mvn test
```

### 5. Run Specific Test Class
```bash
mvn test -Dtest=FlightTests
```

### 6. Run from IDE
- Right-click on `testng.xml` → Run
- Or right-click on any test class → Run as TestNG Test

## 📊 Test Cases Implemented

### ✨ Login Tests (`LoginTests.java`) - **NEW**
- ✅ **TC01**: Valid Login Test
  - Verify successful login with correct credentials
  - Assertions: URL redirect + Dashboard visibility
- ✅ **TC02**: Invalid Email Test
  - Verify login rejection with invalid email
  - Assertions: Remains on login page
- ✅ **TC03**: Invalid Password Test
  - Verify login rejection with invalid password
  - Assertions: Remains on login page or error shown
- ✅ **TC04**: Empty Email Field Test
  - Verify login fails with empty email
  - Assertions: Cannot proceed without email
- ✅ **TC05**: Empty Password Field Test
  - Verify login fails with empty password
  - Assertions: Cannot proceed without password

### Flight Tests (`FlightTests.java`)
- ✅ **TC03**: Verify available flights are displayed after search
  - Login to PHPTRAVELS
  - Navigate to Flights section
  - Search for flights from Cairo to Dubai
  - Validate flights are displayed with correct cities
  - **Assertions**: Flights count > 0, City names present
  
- ✅ **TC04**: Verify selecting a flight opens booking page
  - Complete flight search
  - Click on Select button
  - Validate booking page opens with correct flight details
  - **Assertions**: Booking page displayed, City names present

### Passenger Tests (`PassengerTest.java`) - **ENHANCED**
- ✅ **Passenger Booking Flow**: Complete passenger information entry
  - Login and verify dashboard loaded (**6 assertions added**)
  - Navigate to Flights
  - Search and select flight
  - Fill passenger details (DOB, Nationality, Passport)
  - **NEW Assertions**:
    1. Login successful (URL redirect)
    2. Dashboard loaded (Services menu visible)
    3. Flights page loaded
    4. Search results displayed
    5. Booking page loaded
    6. Passenger details entered

### Search Tests (`SearchTest.java`)
- ✅ **TC01**: Valid Flight Search
  - Test search with Cairo → Dubai
  - **Assertions**: Results count > 0
- ✅ **TC02**: Search Results Contain Correct Cities
  - Verify departure and arrival cities in results
  - **Assertions**: City codes (CAI, DXB) present
- ✅ **TC03**: Search Different Destinations
  - Test with New York → London
  - **Assertions**: NYC/LON codes present
- ✅ **TC04**: Search Loading Indicator
  - Verify loading screen appears and completes
  - **Assertions**: Search completes successfully
- ✅ **TC05**: Select Button Availability
  - Verify Select buttons exist on results
  - **Assertions**: At least one Select button available

### Customer Tests (`CustomerTests.java`) - ⚠️ Not in Suite
_Tests exist but excluded from testng.xml - navigation needs implementation_

### Payment Tests (`PaymentTests.java`) - ⚠️ Not in Suite
_Tests exist but excluded from testng.xml - navigation needs implementation_

---

## 🔧 Recent Improvements (QA Audit Fixes)

### Critical Defects Fixed:
1. ✅ **Login Verification Missing**
   - **Issue**: Tests passed even when login failed
   - **Fix**: Added verification in `DashboardPage` constructor
   - **Impact**: Now throws exception if login fails

2. ✅ **PassengerTest Had Zero Assertions**
   - **Issue**: 20+ actions with no verification
   - **Fix**: Added 6 strategic assertions
   - **Impact**: Now catches failures at each stage

3. ✅ **LoginTests.java Was Missing**
   - **Issue**: No dedicated login test coverage
   - **Fix**: Created comprehensive LoginTests with 5 test cases
   - **Impact**: Complete coverage of authentication scenarios

### Test Reliability Enhancements:
- Added WebDriverWait with explicit conditions
- Enhanced error messages with debugging info
- Added console logging for test flow tracking
- Improved locator strategies with fallbacks

## 📝 Test Credentials
- **Email**: user@phptravels.com
- **Password**: demouser

## 🔍 Page Object Model (POM)
The project follows the Page Object Model design pattern:
- Each page has its own class in `src/main/java/Pages/`
- Locators and actions are encapsulated in page classes
- Tests interact with pages through public methods

## 🐛 Troubleshooting

### Issue: ChromeDriver not found
**Solution**: WebDriverManager automatically downloads the correct driver. Ensure internet connection is available.

### Issue: Tests fail with timeout
**Solution**: Increase timeout values in `config.properties` or check internet connection.

### Issue: Element not clickable
**Solution**: The framework uses JavaScript clicks and explicit waits. If issues persist, check if the page structure changed.

## 📈 Future Enhancements
- [ ] Add more test cases for Customer, Payment, and Search modules
- [ ] Integrate with CI/CD (GitHub Actions, Jenkins)
- [ ] Add Allure or Extent Reports for better reporting
- [ ] Add data-driven testing with Excel/CSV
- [ ] Add parallel execution support
- [ ] Add screenshot capture on failure

## 👥 Team: Bug Slayers
Developed by the Bug Slayers team for PHPTRAVELS automation testing.

## 📄 License
This project is for educational and testing purposes.

---
**Happy Testing! 🚀**
