# Cucumber Selenium Login Automation

## Project Overview
This project automates the login functionality of the SauceDemo application using Selenium WebDriver, Java, Cucumber BDD, TestNG, and Maven.

## Technologies Used
- Java
- Selenium WebDriver
- Cucumber BDD
- Gherkin
- TestNG
- Maven
- Page Object Model (POM)
- Eclipse IDE

## Test Scenarios
1. Login with valid credentials.
2. Login with invalid username and password.
3. Login with valid username and invalid password.
4. Login with empty credentials.

## Application Under Test
https://www.saucedemo.com/

## Framework Structure
```text
CucumberLoginProject
├── src/test/java
│   ├── pages
│   ├── stepdefinitions
│   ├── runners
│   └── utilities
├── src/test/resources
│   └── features
├── pom.xml
├── README.md
└── .gitignore
```

## Execution
Run the TestRunner.java file as a TestNG Test from Eclipse.

Alternatively, execute:

```bash
mvn clean test
```

## Author
Srikanth Thammisetti