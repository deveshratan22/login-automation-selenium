# Login Automation Testing Framework

## Project Overview
This project is a Selenium-based automation framework developed using Java, Maven, and TestNG.
It automates an end-to-end user flow for a demo e-commerce application, including login, product
validation, add-to-cart, and logout functionality.

The framework follows Page Object Model (POM) design to ensure clean, maintainable, and scalable test code.

---

## Tech Stack
- Java 11 (LTS)
- Selenium WebDriver
- TestNG
- Maven
- Chrome Browser
- Extent Reports

---

## Project Structure
login-automation
│
├── src/main/java
│ ├── pages
│ │ ├── LoginPage.java
│ │ ├── ProductsPage.java
│ │ └── MenuPage.java
│ │
│ └── utils
│ ├── ScreenshotUtil.java
│ └── ExtentManager.java
│
├── src/test/java
│ ├── tests
│ │ └── LoginTest.java
│ │
│ └── listeners
│ └── TestListener.java
│
├── testng.xml
├── pom.xml
└── README.md


---

## Automated Test Scenarios
- Valid login with correct credentials
- Invalid login with incorrect credentials
- Verification of Products page after login
- Add product to cart and validate cart count
- Logout functionality verification

---

## Key Automation Concepts Used
- Page Object Model (POM)
- TestNG annotations (`@BeforeMethod`, `@Test`, `@AfterMethod`)
- Explicit waits for dynamic elements
- Screenshot capture on test failure
- Extent HTML report generation using TestNG listeners
- Maven-based test execution

---

## How to Run the Tests
1. Ensure Java 11 and Maven are installed
2. Clone the repository
3. Navigate to project root
4. Run the following command:


mvn clean test

---

## Test Reports
After execution:
- Screenshots for failed tests are saved in the `screenshots/` folder
- HTML execution report is generated at:


---------------------------------------------------


reports/AutomationReport.html

Open the report in a browser to view detailed results.

---

## Test Application
Automation is performed on the following demo site:
https://www.saucedemo.com/

This is a public demo application used only for automation practice.

---

## Notes
- Demo credentials are publicly available and intended for testing purposes
- Chrome is launched in incognito mode to avoid browser password alerts
- Browser is automatically closed after test execution

---

## Author
Devesh  
Automation Testing Enthusiast | Selenium & Java
