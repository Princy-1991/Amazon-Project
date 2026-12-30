# Amazon E2E Web Automation Framework

End-to-End automation testing framework for *Amazon.in* built using *Java, Selenium WebDriver, Cucumber BDD, TestNG, and Page Object Model (POM)*.

## Tech Stack
* *Language:* Java
* *Automation Tool:* Selenium WebDriver
* *BDD Framework:* Cucumber
* *Test Runner / Assertions:* TestNG
* *Design Pattern:* Page Object Model (POM)
* *Build Tool:* Maven

## Project Structure
* src/test/java/Pages – Page classes and locators (LoginPage.java)
* src/test/java/Stepdef – Cucumber Step Definitions (testclass.java)
* src/test/java/hooks – Setup, Teardown & Screenshot on Failure (Hooks.java)
* src/test/java/Runner – Test Runner (Testrunner.java)
* src/test/resources – Cucumber Feature files (login.feature)

## Automated Features (SPRINT-3)
* *AMZ-205:* Product Sorting – Price: Low to High (Ascending verification)
* *AMZ-206:* Product Sorting – Price: High to Low (First 5 products descending verification)
* *AMZ-207:* Product Sorting – Newest Arrivals (Option selection & product refresh verification)
* *AMZ-208:* End-to-End Sorting Validation with automatic *Screenshot on Failure*

## How to Run
1. Clone this repository:
   ```bash
   git clone [https://github.com/Princy-1991/Amazon-Project.git](https://github.com/Princy-1991/Amazon-Project.git)
