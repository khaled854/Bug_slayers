# 🚀 Setup Guide - PHPTRAVELS Automation Project

## 📋 Prerequisites

### 1. Install Java JDK 17 or Higher
- Download from: https://www.oracle.com/java/technologies/downloads/
- Or use OpenJDK: https://adoptium.net/
- After installation, verify:
  ```bash
  java -version
  ```
  Should show version 17 or higher

### 2. Install Maven
- Download from: https://maven.apache.org/download.cgi
- Extract to: `C:\Program Files\Apache\Maven`
- Add to System PATH:
  1. Right-click "This PC" → Properties
  2. Advanced System Settings → Environment Variables
  3. Under "System Variables", find "Path" → Edit
  4. Add: `C:\Program Files\Apache\Maven\bin`
  5. Click OK and restart Command Prompt
- Verify installation:
  ```bash
  mvn --version
  ```

### 3. Install Chrome Browser
- Download from: https://www.google.com/chrome/
- WebDriverManager will automatically handle ChromeDriver

### 4. IDE (Optional but Recommended)
Choose one:
- **IntelliJ IDEA** (Recommended): https://www.jetbrains.com/idea/download/
- **Eclipse**: https://www.eclipse.org/downloads/
- **VS Code** with Java extensions

---

## 🎯 Quick Start

### Method 1: Using Batch Scripts (Easiest)

#### Step 1: Install Dependencies
Double-click: **`install-dependencies.bat`**

This will:
- Check if Maven is installed
- Download all required libraries
- Prepare the project for testing

#### Step 2: Run Tests
Choose one:
- **`run-tests.bat`** - Run with visible browser (see what's happening)
- **`run-tests-headless.bat`** - Run in background (faster, no browser window)

---

### Method 2: Using Command Line

```bash
# Navigate to project directory
cd C:\Users\Khaled\OneDrive\Desktop\Bug_slayers-main\Bug_slayers-main\Selenium_Automation

# Install dependencies
mvn clean install

# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=FlightTests

# Run in headless mode (edit config.properties first)
mvn test
```

---

### Method 3: Using IntelliJ IDEA (Recommended for Development)

#### Step 1: Import Project
1. Open IntelliJ IDEA
2. File → Open
3. Select the `Selenium_Automation` folder
4. Click OK
5. Wait for Maven to download dependencies

#### Step 2: Run Tests
**Option A: Run entire suite**
- Right-click on `testng.xml`
- Select "Run" or "Debug"

**Option B: Run single test**
- Open any test file (e.g., `FlightTests.java`)
- Right-click on the test method
- Select "Run" or "Debug"

**Option C: Run test class**
- Right-click on test class name
- Select "Run 'ClassName'"

---

## ⚙️ Configuration

### Edit Test Settings
Open: `src/test/resources/config.properties`

```properties
# Run tests with/without visible browser
headless=false

# Application URLs
base.url=https://phptravels.com
login.url=https://phptravels.com/login

# Test credentials
test.email=user@phptravels.com
test.password=demouser

# Timeouts
explicit.wait=30
page.load.timeout=45
```

---

## 📁 Project Structure Explained

```
Selenium_Automation/
│
├── src/
│   ├── main/java/Pages/          → Page Object Classes
│   │   ├── LoginPage.java         → Login functionality
│   │   ├── DashboardPage.java     → Dashboard navigation
│   │   ├── FlightsPage.java       → Flight search
│   │   ├── SearchResultsPage.java → Search results
│   │   └── BookingPage.java       → Booking process
│   │
│   └── test/
│       ├── java/
│       │   ├── Base/              → Base test setup
│       │   │   └── baseTest.java
│       │   │
│       │   ├── Flight/            → Flight test cases
│       │   │   └── FlightTests.java
│       │   │
│       │   └── Passenger/         → Passenger test cases
│       │       └── PassengerTest.java
│       │
│       └── resources/
│           └── config.properties  → Configuration file
│
├── pom.xml                        → Maven dependencies
├── testng.xml                     → TestNG suite configuration
├── README.md                      → Project documentation
└── SETUP_GUIDE.md                 → This file
```

---

## 🔍 Troubleshooting

### Problem: "Maven is not recognized"
**Solution:**
1. Install Maven (see Prerequisites section)
2. Add Maven to System PATH
3. Restart Command Prompt
4. Run `mvn --version` to verify

### Problem: "JAVA_HOME not set"
**Solution:**
1. Find Java installation path (e.g., `C:\Program Files\Java\jdk-17`)
2. Add System Variable:
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-17`
3. Restart Command Prompt

### Problem: Tests fail with "ChromeDriver not found"
**Solution:**
- WebDriverManager handles this automatically
- Ensure you have internet connection during first run
- ChromeDriver will be downloaded automatically

### Problem: "Element not clickable" or "Timeout" errors
**Solution:**
- Increase timeout in `config.properties`:
  ```properties
  explicit.wait=60
  page.load.timeout=90
  ```
- Check your internet connection
- Try running in non-headless mode to see what's happening

### Problem: Tests pass locally but fail on another machine
**Solution:**
- Ensure Chrome browser version is updated
- Check internet connection speed
- Verify Java and Maven versions match
- Clear Maven cache: Delete `C:\Users\<YourUser>\.m2\repository`

---

## 🎓 Learning Resources

### Selenium
- Official Docs: https://www.selenium.dev/documentation/
- Tutorial: https://www.guru99.com/selenium-tutorial.html

### TestNG
- Official Docs: https://testng.org/
- Tutorial: https://www.tutorialspoint.com/testng/

### Maven
- Official Guide: https://maven.apache.org/guides/getting-started/
- Tutorial: https://www.baeldung.com/maven

### Page Object Model
- Martin Fowler: https://martinfowler.com/bliki/PageObject.html
- Selenium Guide: https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/

---

## 👥 Team Support

If you face any issues:
1. Check this guide first
2. Review the README.md file
3. Contact team lead
4. Create an issue in the project repository

---

## 📝 Next Steps After Setup

1. ✅ Verify setup by running `FlightTests`
2. ✅ Explore the existing test cases
3. ✅ Understand Page Object Model structure
4. ✅ Add new test cases as needed
5. ✅ Document your test cases

---

**Happy Testing! 🚀**

*Bug Slayers Team*
