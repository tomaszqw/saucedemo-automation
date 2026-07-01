# SauceDemo Test Automation Portfolio

This repository contains two independent test automation implementations for the same web application: **SauceDemo**.

The goal of this project is to demonstrate how the same business scenarios can be automated using different technology stacks, design patterns, and architectural approaches:

* **Playwright + TypeScript**
* **Selenium WebDriver + Java + Cucumber**

Both frameworks validate the same application areas while keeping each implementation independent, readable, and maintainable.

## 🎯 Project Goal

This repository is not intended to compare tools only by popularity or syntax.

The purpose is to show how similar test automation goals can be achieved using two different approaches:

* a Playwright-based framework focused on fast execution, custom fixtures, session management, and concise test scenarios
* a Selenium/Cucumber-based BDD framework focused on business-readable Gherkin scenarios, dependency injection, and stateless Page Objects

This makes it possible to compare architectural decisions independently from the underlying automation tool.

## 🧪 Application Under Test

The automated tests cover the [SauceDemo](https://www.saucedemo.com/) web application.

Main tested business areas:

* Authentication
* Product inventory
* Shopping cart operations
* Checkout process
* Session management
* State persistence validation

## 📂 Project Structure

```text
saucedemo-automation/
├── .github/
│   └── workflows/
│       ├── playwright.yml              # CI pipeline for Playwright suite
│       └── selenium.yml                # CI pipeline for Selenium/Cucumber suite
│
├── playwright-typescript/              # Playwright + TypeScript framework
│   ├── README.md                       # Dedicated Playwright documentation
│   └── ...
│
├── selenium-java-cucumber/             # Selenium + Java + Cucumber framework
│   ├── README.md                       # Dedicated Selenium/Cucumber documentation
│   └── ...
│
├── .gitignore                          # Global multi-stack gitignore
└── README.md                           # Main portfolio documentation
```

## 🚀 Frameworks Overview

| Framework               | Language   | Test Runner              | Main Approach / Patterns                               | Documentation                                               |
| ----------------------- | ---------- | ------------------------ | ------------------------------------------------------ | ----------------------------------------------------------- |
| **Playwright**          | TypeScript | Playwright Test          | Page Object Model, custom fixtures, session management | [Read Playwright README](./playwright-typescript/README.md) |
| **Selenium + Cucumber** | Java       | JUnit 5 / JUnit Platform | BDD, stateless Page Object Model, PicoContainer DI     | [Read Selenium README](./selenium-java-cucumber/README.md)  |

## 🏗️ Architecture Overview

### Playwright + TypeScript

The Playwright framework focuses on fast and reliable UI test execution.

Main characteristics:

* Page Object Model
* Custom Playwright fixtures
* Automatic session management
* Independent test scenarios
* Built-in auto-waiting
* Parallel test execution
* HTML test reporting
* GitHub Actions CI

### Selenium + Java + Cucumber

The Selenium framework focuses on BDD-style test automation and business-readable test scenarios.

Main characteristics:

* Behavior-Driven Development with Cucumber
* Stateless Page Object Model
* Lazy element lookup based on Selenium `By` locators
* PicoContainer dependency injection
* Reusable login flow
* Gherkin feature files organized by business functionality
* Maven-based execution
* GitHub Actions CI

## 📋 Test Coverage Matrix

Both implementations cover the same core business areas:

| Area               | Playwright + TypeScript | Selenium + Java + Cucumber |
| ------------------ | :---------------------: | :------------------------: |
| Authentication     |            ✅            |              ✅             |
| Product inventory  |            ✅            |              ✅             |
| Shopping cart      |            ✅            |              ✅             |
| Checkout process   |            ✅            |              ✅             |
| Session management |            ✅            |              ✅             |
| State persistence  |            ✅            |              ✅             |

## ⚙️ Continuous Integration

The repository contains separate GitHub Actions workflows for both frameworks.

```text
.github/workflows/
├── playwright.yml
└── selenium.yml
```

Each workflow runs only when the related project or workflow file changes.

| Workflow         | Triggered by changes in                                        | Executes                                               |
| ---------------- | -------------------------------------------------------------- | ------------------------------------------------------ |
| `playwright.yml` | `playwright-typescript/**`, `.github/workflows/playwright.yml` | Playwright test suite and uploads HTML report artifact |
| `selenium.yml`   | `selenium-java-cucumber/**`, `.github/workflows/selenium.yml`  | Selenium/Cucumber test suite through Maven             |

## ▶️ Running Tests Locally

### Playwright + TypeScript

```bash
cd playwright-typescript
npm install
npx playwright test
```

Show Playwright HTML report:

```bash
npx playwright show-report
```

Run Playwright tests by tag:

```bash
npx playwright test --grep "@smoke"
```

### Selenium + Java + Cucumber

```bash
cd selenium-java-cucumber
mvn clean test
```

Run Selenium tests in headless Chrome mode:

```bash
mvn clean test -Dbrowser=chrome-headless
```

Run Selenium tests by Cucumber tag:

```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

## 🏷️ Tags Strategy

Example tags used across the test suites:

* `@smoke` — critical path checks
* `@regression` — broader regression test coverage
* `@auth` — authentication and login-related scenarios
* `@checkout` — shopping cart and checkout scenarios
* `@session` — session and state persistence validation

## 📐 Design Principles

The project follows several common test automation design principles:

* keep test scenarios focused on business behavior
* separate test intent from implementation details
* avoid unnecessary abstraction
* use Page Objects for UI interaction logic
* keep test data explicit and readable
* make tests independent and repeatable
* use framework-native mechanisms where they provide enough value
* document actual application behavior instead of assumed business rules

## ⚠️ Known Limitations

SauceDemo intentionally contains simplified behaviors that differ from production-grade e-commerce systems.

Test scenarios document actual system behavior rather than assumed business expectations.

Where application behavior differs from common industry practices, each framework validates the implemented behavior and treats it as the source of truth.

## 📚 Detailed Documentation

Each framework has its own dedicated README file:

* [Playwright + TypeScript README](./playwright-typescript/README.md)
* [Selenium + Java + Cucumber README](./selenium-java-cucumber/README.md)
