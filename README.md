# Selenium Cucumber Java BDD

Comprehensive test automation project for Advantage Online Shopping using Selenium WebDriver, Cucumber (Gherkin), JUnit and Maven.

---

## Project Overview

- **Purpose:** End-to-end UI tests to validate shopping flows (login, product purchase, checkout) on the Advantage Online Shopping demo site.
- **Stack:** Java, Selenium WebDriver, Cucumber (Gherkin), JUnit 5, Maven.

## Repository Structure

- `pom.xml` - Maven project file with dependencies and plugins.
- `src/test/java` - test sources (step definitions, page objects, runners, hooks).
  - `com.advantageonlineshopping.pages` - Page Object classes.
  - `com.advantageonlineshopping.stepdefinitions` - Cucumber step definitions.
  - `com.advantageonlineshopping.runners` - JUnit/Cucumber test runner(s).
  - `com.advantageonlineshopping.hooks` - Setup/teardown hooks.
- `src/test/resources/com/advantageonlineshopping/features` - Gherkin feature files.
- `target` - build output and generated test reports.

## Prerequisites

- Java JDK (11 or newer). Verify with `java -version`.
- Apache Maven (3.6+). Verify with `mvn -v`.
- Google Chrome (keep ChromeDriver / Selenium compatibility in mind) or another Chromium-based browser.
- Internet access to run tests against the demo site (or update the base URL in config to a local staging instance).

## Configuration

Project configuration is stored in `src/test/resources/com/advantageonlineshopping/config.properties`.

- Update browser or environment-specific values there if needed (e.g., base URL, credentials).

## Running Tests

Run the full test suite with Maven:

```bash
mvn clean test
```

Or run the Maven lifecycle to produce packaged results:

```bash
mvn clean verify
```

To run a specific runner class (example):

```bash
mvn -Dtest=com.advantageonlineshopping.runners.TestRunner test
```

If your project uses Cucumber tags (see `src/test/resources/.../features`), you can configure the runner to filter by tags. Check the runner implementation (`src/test/java/.../runners/TestRunner.java`) for the exact system properties or annotations supported.

## Test Reports

- HTML report: `target/cucumber-reports/cucumber.html`
- JSON report: `target/cucumber-reports/cucumber.json`

Open the HTML report in a browser after a run to view scenarios, steps and screenshots (if configured).

## Common Issues & Troubleshooting

- SLF4J warnings like `No SLF4J providers were found` are benign for test runs but can be silenced by adding a logging implementation dependency if desired.
- Chromium / CDP warnings in logs (e.g., `Unable to find CDP implementation matching`) indicate a mismatch between Selenium DevTools support and your browser version. A common resolution is adding a devtools dependency that matches the browser CDP version, for example:

```xml
<!-- Example: adapt version to match your browser & Selenium version -->
<dependency>
  <groupId>org.seleniumhq.selenium</groupId>
  <artifactId>selenium-devtools-v86</artifactId>
  <version>4.27.0</version>
</dependency>
```

- If browser automation fails to start, ensure Chrome/Chromium is installed and that the driver is compatible with the browser version. Consider using WebDriverManager or keeping the Selenium and driver versions aligned.
- If tests are skipped, inspect the runner annotations and the feature files' tags. The logs printed by Maven (Surefire) show the executed scenarios and tags.

## Development Notes

- Page Objects live under `com.advantageonlineshopping.pages` and are designed to encapsulate UI interactions.
- Step definitions should keep assertions in the step or delegate to Page Objects for verification.

## Adding New Tests

1. Add a new `.feature` file in `src/test/resources/com/advantageonlineshopping/features` describing the scenario in Gherkin.
2. Implement step definitions in `src/test/java/com/advantageonlineshopping/stepdefinitions` or reuse existing steps.
3. Add or reuse Page Object methods in `com.advantageonlineshopping.pages`.
4. Run the feature locally with `mvn -Dtest=com.advantageonlineshopping.runners.TestRunner test` or via your IDE.

## Assessment Context

This repository implements the assessment requirements for the Advantage Online Shopping automation task.

- Automates the end-to-end business flow from login through speaker purchase and logout.
- Uses Java, Selenium WebDriver, Cucumber with Gherkin, Maven, and a Page Object Model structure.
- Produces an HTML report for Cucumber test execution via `target/cucumber-reports/cucumber.html`.
- Covers a credit-card purchase path and validates the successful order/confirmation page.

> Note: Chrome is the current working browser configuration. Edge support is included in the design but is not stable at this time and will be improved later.

## Future Improvements

- Add a dedicated feature and step definitions for account creation/registration, including the mandatory field flow and registration validation.
- Improve Edge browser support so tests can run reliably in both Chrome and Edge.
- Add explicit data-driven support for credentials and payment scenarios via external test data files (CSV/JSON).
- Refactor WebDriver setup into a browser factory to centralize multi-browser configuration and make cross-browser execution easier.
- Add a logging configuration file (e.g. `logback-test.xml`) to control debug output and make reports more readable.
- Add more validations around payment success, order number capture, and cart summary checks.
- Add retry or recovery logic for temporary overlays/loader blocks before clicking elements.
- Add a README section documenting which feature files map to which business scenarios and tags used for selective execution.
