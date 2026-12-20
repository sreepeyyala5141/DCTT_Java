# DCTT

Cucumber (BDD) + Selenium WebDriver + TestNG framework in Java, with the Page Object Model.

## Requirements

- JDK 17 or newer
- Maven 3.9 or newer
- Chrome (or Firefox / Edge). Selenium 4 downloads the matching driver by itself.

## Run

```
mvn clean test                                   # all scenarios, headless
mvn test -Dcucumber.filter.tags="@smoke"         # only @smoke
mvn test -Dheadless=false                        # watch the browser
mvn test -Dbrowser=firefox                       # chrome | firefox | edge
mvn test -Dthreads=3                             # 3 scenarios in parallel
mvn test -Dremote.url=http://localhost:4444/wd/hub   # Selenium Grid
```

Reports: `target/cucumber-reports/report.html` and `report.json`. A screenshot is attached to every failed scenario.

## Structure

```
DCTT/
  pom.xml
  src/test/java/com/dctt/
    config/ConfigReader.java       settings (-D, env var, config.properties)
    driver/DriverFactory.java      ThreadLocal WebDriver, chrome/firefox/edge/grid
    pages/BasePage.java            explicit waits and common actions
    pages/BankLoginPage.java       sample page object
    context/TestContext.java       page objects shared inside one scenario (PicoContainer)
    hooks/Hooks.java               start browser, screenshot on failure, quit
    steps/LoginSteps.java          step definitions
    runners/TestRunner.java        TestNG + Cucumber runner
    utils/DataGenerator.java       dynamic data with Datafaker
  src/test/resources/
    config.properties
    features/login.feature
  .github/workflows/tests.yml
```

## Add a new feature (4 steps)

1. Write `src/test/resources/features/<name>.feature`.
2. Create `pages/<Name>Page.java` extending `BasePage`.
3. Add a method for it in `TestContext`: `public <Name>Page <name>() { ... }`.
4. Create `steps/<Name>Steps.java` that takes `TestContext` in its constructor.

## Rules used in this framework

- Explicit waits only. No Thread.sleep, no implicit wait.
- Locators live only in page objects. Pages return state, steps assert.
- Locator order: id, data-testid, CSS, XPath.
- Every scenario gets its own browser, so scenarios never depend on each other.
- Use `DataGenerator` for dynamic values.

## Sample feature

`login.feature` targets https://qaplayground.com/bank/login. The locators in `BankLoginPage.java` are marked
CONFIRM. Check them with Chrome DevTools before relying on the tests.
