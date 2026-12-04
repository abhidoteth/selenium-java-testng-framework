# selenium-java-testng-framework

[![UI tests](https://github.com/abhidoteth/selenium-java-testng-framework/actions/workflows/ui-tests.yml/badge.svg)](https://github.com/abhidoteth/selenium-java-testng-framework/actions/workflows/ui-tests.yml)
![Java 17+](https://img.shields.io/badge/Java-17%2B-orange)
![Selenium 4](https://img.shields.io/badge/Selenium-4-43B02A)
![TestNG](https://img.shields.io/badge/TestNG-7-blue)

A UI test framework for [Swag Labs (saucedemo.com)](https://www.saucedemo.com), a public demo shop made for practising test automation. Selenium 4 with Java and TestNG, built on the Page Object Model. GitHub Actions runs it on Chrome and Firefox on every push, every pull request and once a day.

| | |
|---|---|
| **Regression tests** | 16 (login, cart, sorting, checkout), all passing |
| **Known-bug tests** | 3, each one catches a real defect in the demo app |
| **Browsers** | Chrome and Firefox, headless, in parallel |
| **Flaky-test policy** | no fixed sleeps; 1 retry on CI only, and a retried pass stays visible in the report |

## Run it

You need Java 17 or newer, Maven and Chrome. Selenium Manager downloads the right driver by itself.

```bash
git clone https://github.com/abhidoteth/selenium-java-testng-framework.git
cd selenium-java-testng-framework
mvn test
```

Options, all with `-D`:

```bash
mvn test -Dbrowser=firefox            # chrome (default) or firefox
mvn test -Dheadless=false             # watch the browser
mvn test -Dgroups=smoke               # only the smoke tests
mvn test -Dsuite=known-bugs.xml       # the known-bug suite (these fail on purpose)
```

## What it covers

| Area | Test | What it checks |
|---|---|---|
| Login | Valid login | Lands on the product list with all 6 products |
| Login | 5 bad logins (data-driven) | Locked-out user, wrong password, unknown user, empty username, empty password: each gets its exact error and stays on the login page |
| Login | Logout | Back on login, and opening `/inventory.html` directly is blocked |
| Cart | Add items | Badge count and the items in the cart match what was added |
| Cart | Remove items | Badge goes down, and disappears when the cart is empty |
| Cart | Reload | The cart survives a page reload |
| Sorting | Price low-high, high-low, name Z-A | The order on screen is compared with a sorted copy of itself, not a hard-coded list |
| Checkout | Full order | Login to "Thank you for your order!" |
| Checkout | Totals | Item total, 8% tax and total add up to the cent (BigDecimal, no float rounding) |
| Checkout | Required fields | First name, last name and postal code each give their own error |

## Bugs found

The demo app has a `problem_user` account with defects built in. `KnownBugTests` asserts the **correct** behaviour, so each test fails while its bug is there. They run in a separate suite and CI job, the way a team keeps open defects visible without blocking every build. If one ever passes, CI flags it so the test can move into the main suite.

| # | Bug | Expected | Actual |
|---|---|---|---|
| BUG-1 | Every product shows the same image | 6 different product images | 1 image used for all 6 |
| BUG-2 | "Price (low to high)" does not sort | Cheapest first ($7.99) | Order unchanged ($29.99 first) |
| BUG-3 | Checkout's Last Name field drops what you type | Form goes through when every field is filled | "Error: Last Name is required" |

## How it is built

```text
src/test/java/io/github/abhidoteth/
  core/    Config         every setting in one place, overridable with -D
           DriverFactory  one browser per thread (ThreadLocal), Chrome or Firefox, headless
           BaseTest       fresh browser before each test, closed after, even on failure
           FailureListener  screenshot on failure + adds the retry rule to every test
           RetryOnce      0 retries locally, 1 on CI
  pages/   LoginPage, InventoryPage, CartPage, CheckoutPage   (Page Object Model)
  tests/   LoginTests, CartTests, SortTests, CheckoutTests, KnownBugTests
testng.xml        main suite, methods in parallel, known bugs excluded
known-bugs.xml    the known-bug suite
```

- **Locators:** the app's `data-test` attributes, which don't change when the styling does. No XPath based on layout.
- **Waits:** every action waits for a real condition (visible, clickable). There is no `Thread.sleep` anywhere.
- **Parallel runs:** each test has its own browser through a `ThreadLocal` driver. An early version shared one driver field between threads and tests broke each other's sessions; the fix is in `BaseTest.driver()`.
- **React inputs:** `clear()` empties the field on screen but not React's state, so the old value came back on submit. `BasePage.type()` uses select-all + delete, which React does register.
- **Failures:** a screenshot is saved to `target/screenshots/`, and CI uploads it with the TestNG report.

## CI

`.github/workflows/ui-tests.yml`:

- **Regression:** Chrome and Firefox in parallel. The report and screenshots are uploaded on every run.
- **Known bugs still reproduce:** runs `known-bugs.xml` and passes only if those tests fail.
