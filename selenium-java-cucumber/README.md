[![Selenium Cucumber Tests](https://github.com/tomaszqw/saucedemo-automation/actions/workflows/selenium.yml/badge.svg)](https://github.com/tomaszqw/saucedemo-automation/actions/workflows/selenium.yml)

# SauceDemo Automation - Selenium + Cucumber

## Overview

A stateless BDD test automation framework for the SauceDemo web application.

The project combines **Behavior-Driven Development (BDD)** principles with a **Stateless Page Object Model** architecture to create maintainable, reliable, and business-readable automated test scenarios.

The framework focuses on clear separation of concerns, reusable test components, and stable Selenium execution through lazy element resolution and dependency injection.

## 🚀 Tech Stack

* **Language:** Java 25
* **BDD Framework:** Cucumber JVM
* **Automation Tool:** Selenium WebDriver
* **Test Runner:** JUnit 5 / JUnit Platform
* **Dependency Injection:** PicoContainer
* **Build Tool:** Maven
* **Design Patterns:** Stateless Page Object Model (POM), Component/Composition Pattern
* **CI/CD:** GitHub Actions

## 🎯 Test Scope

The framework covers the following business areas:

* Authentication
* Product inventory
* Shopping cart operations
* Checkout process
* Session management
* State persistence validation

## 🏗️ Core Architectural Features

### Stateless Page Objects

Page Objects are instantiated on demand and do not store UI state between actions.

The browser DOM remains the single source of truth, reducing coupling between test logic and page implementation.

### Lazy Element Lookup

Elements are resolved using Selenium `By` locators at the moment of interaction rather than being stored as long-lived `WebElement` references.

This approach significantly reduces the risk of stale element issues and improves execution stability on dynamic web pages.

### PicoContainer Integration

Shared infrastructure and test data are managed through PicoContainer.

This enables clean dependency injection across Step Definitions while keeping UI logic, test state, and infrastructure responsibilities separated.

### Business-Oriented Step Definitions

Step Definitions are designed around business actions rather than implementation details.

Feature files remain readable for non-technical stakeholders while maintaining high reusability across scenarios.

### Reusable Data Assertions

Gherkin Data Tables are mapped to Java test data models, reducing assertion boilerplate and improving maintainability.

## 📂 Project Structure

```text
src/test/
├── java/
│   └── pl/
│       └── tomaszqw/
│           ├── config/      # WebDriver configuration and browser factory
│           ├── flows/       # Reusable business-level flows, such as authentication flow
│           ├── models/      # Test data models and domain objects
│           ├── pages/       # Stateless Page Objects and UI interaction logic
│           └── steps/       # Cucumber Step Definitions and scenario orchestration
└── resources/
    └── features/            # Business-readable Gherkin specification files
```

## 📋 Feature Files

Feature files are organized by business functionality:

* `authentication.feature`
* `checkout_and_order_processing.feature`
* `inventory_and_cart.feature`
* `product_catalog_integrity.feature`
* `session_and_state.feature`

## 🏷️ Tags Strategy

The suite uses tags to control test execution scope:

* `@smoke` — critical path checks
* `@regression` — broader regression test coverage
* `@auth` — authentication and login-related scenarios
* `@checkout` — shopping cart and checkout scenarios
* `@session` — session and state persistence validation

## ▶️ Running Tests

### Run All Tests

```bash
mvn clean test
```

### Run Tests in Headless Chrome Mode

```bash
mvn clean test -Dbrowser=chrome-headless
```

### Run Tests by Tag

```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

### Test Reports

Test execution reports are generated under the `target/` directory after the Maven test run.

## 📐 Design Decisions

The framework was designed to:

* separate business intent from implementation details
* maximize Step Definition reusability
* maintain readable and concise feature files
* avoid stale UI state through stateless Page Objects
* reduce duplication through reusable business-level flows and components where justified
* support long-term maintainability and scalability
* document actual application behavior instead of assumed business rules

## ⚙️ Continuous Integration

A GitHub Actions workflow automatically sets up Java, restores Maven dependencies, executes the Selenium Cucumber test suite, and runs tests in headless Chrome mode.

The workflow is defined in:

```text
.github/workflows/selenium.yml
```

## ⚠️ Known Limitations

SauceDemo intentionally contains simplified behaviors that differ from production-grade e-commerce systems.

Test scenarios document actual system behavior rather than assumed business expectations.

Where application behavior differs from common industry practices, the framework validates the implemented behavior and treats it as the source of truth.
