# Salesforce Automation Framework (Maven + Java + Selenium + Cucumber)

This repository contains an enterprise-ready test automation scaffold for Salesforce using:
- Java 17
- Maven
- Selenium 4
- Cucumber (BDD)
- JUnit 5
- Allure for reporting

Quick start
1. Configure `src/test/resources/config.properties` with your target environment and credentials.
2. Run `mvn -B clean test -Dheadless=true` to execute tests locally in headless mode.
3. Generate Allure report: `mvn allure:report` or collect `target/allure-results` and open with `allure serve`.

Structure
- `src/test/resources/features/` - BDD Feature files
- `src/test/java/` - step defs, page objects, utils

See the `features/` folder for sample scenarios and the `src/test/java` folder for test scaffolding.

---

Running against Sandbox / Production
- Use Maven profiles to run against different orgs:
  - Sandbox: `mvn clean test -Psandbox -Dusername=<user> -Dpassword=<pwd>`
  - Production: `mvn clean test -Pproduction -Dusername=<user> -Dpassword=<pwd>`
- Prefer storing credentials in a secrets manager (GitHub Secrets / Azure Key Vault) and passing into CI.

BrowserStack / Cloud Grid
- The framework contains spots to integrate BrowserStack or a Selenium Grid; if you want, I can add a `browserstack` profile and example capabilities next.

API Tests (RestAssured)
- A scaffold for API tests is available in `src/test/java/utils/RestAssuredClient.java`.
- For Salesforce REST API, implement OAuth token retrieval (username-password or connected app flow) and pass `Authorization: Bearer <token>` header.
- Example feature: `src/test/resources/features/api/create_lead_api.feature` shows an API->UI verification flow.

