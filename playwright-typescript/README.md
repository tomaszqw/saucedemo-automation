[![Playwright Tests](https://github.com/tomaszqw/saucedemo-automation/actions/workflows/playwright.yml/badge.svg)](https://github.com/tomaszqw/saucedemo-automation/actions/workflows/playwright.yml)

# SauceDemo Automation - Playwright

## Overview

A UI test automation framework for the SauceDemo web application built with Playwright and TypeScript.

The project focuses on fast, reliable, and maintainable end-to-end testing by leveraging Playwright's built-in capabilities together with a clean Page Object architecture, reusable fixtures, and independent test scenarios.

The framework emphasizes simplicity, readability, and minimal boilerplate while maintaining a scalable project structure suitable for larger automation suites.

## 🚀 Tech Stack

* **Language:** TypeScript
* **Automation Tool:** Playwright
* **Test Runner:** Playwright Test
* **Assertions:** Playwright Assertions
* **Build Tool:** Node.js / npm
* **Design Patterns:** Page Object Model (POM), Playwright Fixtures
* **CI/CD:** GitHub Actions

## 🎯 Test Scope

The framework covers the following business areas:

* Authentication
* Product inventory
* Shopping cart operations
* Checkout process
* Session management
* State persistence validation

## ✨ Framework Highlights

- Stateless Page Objects
- Custom Playwright Fixtures
- Automatic session management
- Parallel test execution
- GitHub Actions CI
- HTML test reporting

## 🏗️ Core Architectural Features

### Page Object Model

UI interactions are encapsulated inside dedicated Page Objects, keeping test cases focused on business behaviour rather than implementation details.

### Custom Fixtures

Playwright fixtures manage browser setup, page initialization, and dependency injection for test execution, providing concise and reusable test code.

### Independent Test Scenarios

Each test is designed to execute independently and can be run in isolation or in parallel without relying on the execution order of other tests.

### Automatic Waiting

The framework relies on Playwright's built-in auto-waiting mechanisms instead of explicit sleeps, improving stability and reducing flaky tests.

## 📂 Project Structure

```text
src
├── components
├── fixtures
├── pages
├── test-data
└── tests
```

### Package Responsibilities

| Package      | Responsibility                                                           |
| ------------ |--------------------------------------------------------------------------|
| `components` | Reusable UI sub-components and shared element locators                   |
| `fixtures`   | Custom Playwright fixtures for page object initialization and test setup |
| `pages`      | Page Objects encapsulating UI interactions                               |
| `test-data`  | Static test data, configurations, and TypeScript models                  |
| `tests`      | End-to-end test scenarios                                                |

## 🏷️ Tags

Examples:

```text
@smoke
@regression
@auth
@checkout
@session
```

## ▶️ Running Tests

### Install Dependencies

```bash
npm install
```

### Run All Tests

```bash
npx playwright test
```

### Run Tests by Tag

```bash
npx playwright test --grep "@smoke"
```

### Show HTML Report

```bash
npx playwright show-report
```

## 📐 Design Decisions

The framework was designed to:

* separate business intent from implementation details
* maximize Page Object reusability
* keep test scenarios concise and expressive
* leverage Playwright's built-in waiting mechanisms instead of explicit synchronization
* support fast parallel execution
* maintain a scalable and maintainable project structure

## ⚙️ Continuous Integration

A GitHub Actions workflow automatically installs dependencies, executes the Playwright test suite, generates an HTML report, and uploads test artifacts for workflow runs.

## ⚠️ Known Limitations

SauceDemo intentionally contains simplified behaviors that differ from production-grade e-commerce systems.

Test scenarios document actual system behavior rather than assumed business expectations.

Where application behavior differs from common industry practices, the framework validates the implemented behavior and treats it as the source of truth.
