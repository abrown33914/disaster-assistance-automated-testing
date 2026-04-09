# DisasterAssistance.gov Automated Test Suite

## Overview
This project is an automated testing suite built using Selenium WebDriver and TestNG to validate key user-facing features of the DisasterAssistance.gov website.

The purpose of this project is to simulate real user interactions and ensure that critical functionality such as navigation, search, FAQs, sign-in, and forms are working correctly.

---

## Project Goal
The goal of this test suite is to:
- Verify that core website features function properly
- Detect issues such as broken links, failed redirects, or missing content
- Simulate real user behavior through automated testing

This is especially important because DisasterAssistance.gov is a critical public resource used during emergencies.

---

## Technologies Used
- Java – Primary programming language
- Selenium WebDriver – Browser automation
- TestNG – Test framework and execution
- Maven – Dependency management
- ChromeDriver – Browser for test execution
- IntelliJ IDEA – Development environment
- GitHub – Version control

---

## Project Structure
```
src/
 └── test/java/
      ├── BaseTest.java
      ├── HomePageContent.java
      ├── HeaderNavigation.java
      ├── SearchFunctionality.java
      ├── FaqPage.java
      ├── GetAssistancePages.java
      ├── WhatToExpectFlow.java
      ├── SignInAndRedirect.java
      └── FooterAndBanner.java

testng.xml
pom.xml
```

---

## Test Suite Summary
- Total Classes: 8  
- Total Tests: 40  
- Tests per Class: 5  

### Test Coverage
The test suite covers:
- Homepage content and UI elements  
- Navigation links and page transitions  
- Search functionality with multiple queries  
- FAQ interactions and content validation  
- Form inputs (checkboxes, radio buttons, dropdowns)  
- Sign-in flow and redirects  
- Footer elements and compliance links  

---

## How It Works
Each test follows this workflow:
1. Launch browser (Chrome)
2. Navigate to a target page
3. Perform actions (click, type, scroll, refresh)
4. Validate expected results using assertions
5. Move to next test

All test classes extend a shared BaseTest class, which:
- Initializes the WebDriver
- Sets timeouts
- Closes the browser after execution

---

## Running the Tests

### Option 1: IntelliJ (Recommended)
1. Open project in IntelliJ
2. Locate testng.xml
3. Right-click → Run 'testng.xml'

### Option 2: Maven (if configured)
mvn clean test

---

## Test Execution
- Tests are executed sequentially using testng.xml
- Each class runs independently with its own setup and teardown
- Output is displayed in the console and TestNG reports

---

## Test Reports
After execution, TestNG generates an HTML report showing:
- All test classes
- Individual test methods
- Pass/fail results

To view the report:
test-output/index.html

---

## Key Features
- Simulates real user behavior (not just static checks)
- Covers both UI elements and functional workflows
- Handles scrolling, clicking, navigation, and form interaction
- Organized and modular test structure

---

## Challenges Faced
- Dynamic elements and page load timing
- Handling scrolling and hidden elements
- Ensuring stable element selection (XPath/CSS)
- Managing waits for reliable execution

---

## Future Improvements
- Cross-browser testing (Firefox, Edge)
- Parallel test execution
- More advanced form submission testing
- Integration with CI/CD pipelines
- Improved handling of dynamic content and waits

---

## Team Members
- Allison Brown  
- Ricardo Figueroa  

---

## References
- https://www.disasterassistance.gov/
- https://www.selenium.dev/documentation/
- https://testng.org/doc/
- https://maven.apache.org/

---

## Notes
This project was developed as part of:
CEN 4072 – Software Testing (Spring 2026)
