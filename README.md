# Banking Automation (Selenium + Java + TestNG)

Automation framework for the ParaBank demo banking website
(https://parabank.parasoft.com).

## Tech stack
- Java, Selenium WebDriver 4, TestNG, Maven
- Page Object Model (LoginPage, RegisterPage, AccountPage)

## Flow covered
Register -> Accounts Overview -> Open Savings Account -> Transfer Funds -> Bill Pay -> Request Loan -> Logout

## TestNG features used
- Annotations, assertions, priority
- dependsOnMethods, alwaysRun, enabled=false, invocationCount
- DataProvider, groups (smoke / regression)
- ITestListener with screenshot on failure

## How to run
1. Import as a Maven project in Eclipse
2. Right click testng.xml -> Run As -> TestNG Suite
