# BookToScrape – UI Test Automation

[![UI Tests](https://github.com/tenev89/books-to-scrape-ui-automation/actions/workflows/tests.yml/badge.svg)](https://github.com/tenev89/books-to-scrape-ui-automation/actions/workflows/tests.yml)

UI test automation project for the demo bookstore [books.toscrape.com](https://books.toscrape.com). It's written in Java with Selenium WebDriver and TestNG, uses Allure for reporting, logs every action with SLF4J + Logback and runs on GitHub Actions.

![Allure report](docs/allure-report.png)

## Tech stack

| Area | Tool |
|------|------|
| Language | Java 17 |
| Browser automation | Selenium WebDriver 4 |
| Test framework | TestNG |
| Reporting | Allure (steps from `@Step`) |
| Logging | SLF4J + Logback (console and `target/logs/tests.log`) |
| Build tool | Maven |
| CI | GitHub Actions (headless Chrome, Allure report published to GitHub Pages) |

## Project structure

```
├── .github/workflows/tests.yml         – CI pipeline
├── testng.xml                          – test suite
└── src
    ├── main/java/project/automation    – the framework
    │   ├── elements/                   – element types with their actions and checks
    │   │   ├── Element.java            – base class: click, getText, verifyText...
    │   │   └── Table.java              – adds reading and checking of rows
    │   ├── components/                 – reusable page parts
    │   │   ├── SideBar.java            – category sidebar
    │   │   └── PageIndicator.java      – pagination
    │   ├── pages/                      – page objects
    │   │   ├── HomePage.java
    │   │   ├── CategoryPage.java
    │   │   └── BookPage.java
    │   └── utils/Browser.java          – starts and closes the browser
    └── test                            – the tests
        ├── java/project/automation
        │   ├── core/BaseTest.java      – browser setup/teardown, logs each test's result
        │   └── tests/                  – test classes
        └── resources/                  – Allure and Logback config
```

The project uses the **Page Object Model** with typed elements:
- **Elements** (`elements/`) hold the actions and the `verify...` methods, such as `click()`, `verifyText(...)` or `verifyAbsent()`. Every element has a readable name that appears in the logs, the report and the failure messages. A new type extends `Element`.
- **Page objects** (`pages/`, `components/`) only declare their elements and the navigation. They contain no assertions.
- **Tests** (`src/test`) hold the expected data and read like the user flow:

```java
HomePage.open();
HomePage.OLIO_BOOK.click();
BookPage.PRICE.verifyText("£23.88");
```

## Test cases

| ID | Test | Class |
|----|------|-------|
| TC01 | Home page loads with the expected structure | `SuccessfulLoadingOfHomePageTest` |
| TC02 | Category navigation filters correctly | `SideBarCategoriesFiltersTest` |
| TC03 | Selecting a particular book opens its page | `SelectingParticularBookTest` |
| TC04 | Next page loads | `NextPageShowsDistinctBooksTest` |
| TC05 | Next button is absent on the last page | `NextButtonAbsentOnLastPageTest` |
| TC06 | Price is displayed correctly | `PriceIsDisplayedCorrectlyTest` |
| TC07 | Product information table contains complete data | `ProductInformationTest` |

[TEST_CASES.md](TEST_CASES.md) has the full steps and expected results.

## Prerequisites

- JDK 17 or newer
- Maven 3.9+
- Google Chrome. Selenium Manager downloads the matching ChromeDriver automatically.
- [Allure CLI](https://allurereport.org/docs/install/), only needed to view the report locally (or use `npx allure-commandline`, which needs Node.js)

## Running the tests

Run the whole suite from [testng.xml](testng.xml):

```
mvn clean test
```

Run without opening a browser window (headless), the same way CI does:

```
mvn clean test -Dheadless=true
```

Run one test class:

```
mvn test -Dtest=ProductInformationTest
```

## Allure report

The tests write their results to `target/allure-results`.

Open the report in a browser:

```
allure serve target/allure-results
```

Or generate a static report in `target/allure-report`:

```
allure generate target/allure-results --clean -o target/allure-report
```

Without the Allure CLI installed, use `npx allure-commandline` in place of `allure` in either command.

The report shows:
- every test with its status and duration
- each step the test performed (for example *Open the home page*, *Verify Book price is "£23.88"*)

## Logging

Every browser action is logged with SLF4J + Logback, both to the console and to `target/logs/tests.log` (recreated on each run). The configuration is in [logback-test.xml](src/test/resources/logback-test.xml). Example:

```
10:15:02.114 INFO  BaseTest - Starting test: examinePrice
10:15:02.120 INFO  Browser - Opening chrome (headless: false)
10:15:05.002 INFO  Element - Clicking "Olio" book (By.cssSelector: h3 a[title="Olio"])
10:15:05.640 INFO  Element - Reading the text of Book price (By.cssSelector: .product_main .price_color)
10:15:05.701 INFO  BaseTest - Test passed: examinePrice
10:15:05.705 INFO  Browser - Closing chrome
```

## Continuous integration

The [GitHub Actions workflow](.github/workflows/tests.yml) runs on every push to `main`, on pull requests, and on demand from the **Actions** tab. Each run:

1. Sets up Java 17 and runs the tests in headless Chrome.
2. Generates the Allure report, even when tests fail.
3. Uploads the report and the test log as build artifacts.
4. On `main`, publishes the report to GitHub Pages.

To turn on GitHub Pages publishing, go to **Settings → Pages** in the repository and set **Source** to **GitHub Actions**.
