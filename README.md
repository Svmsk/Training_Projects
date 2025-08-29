# Airline QA Project (BlazeDemo)

A complete end-to-end QA automation project for an airline booking demo site (BlazeDemo).  
Includes: Selenium Web UI (Page Object Model), TestNG, REST Assured API test, Postman collection + Newman script, Jenkins pipeline example, and basic JMeter smoke plan.

## Pre-requisites
- Java 11+
- Maven 3.6+
- Chrome browser (for UI tests)
- Node.js + npm (for Newman / Postman runs)
- (Optional) JMeter for performance smoke
- (Optional) Allure CLI if you want to generate Allure reports

## Project structure
See the repository tree. Page objects are under `src/main/java/com/airline/pages`. Tests are under `src/test/java/com/airline/tests`.

## How to run locally (UI + API)
1. Clone repo and open in VSCode.
2. Build & run tests:
   ```bash
   mvn -B test
