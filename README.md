# SauceDemo and Star Wars API tests

This project contains Selenium UI tests for [Swag Labs](https://www.saucedemo.com/) and API tests for the [Star Wars API](https://swapi.dev/api/people/).

## Requirements

- JDK 17 or newer
- Maven 3.9 or newer
- Chrome, Firefox, or Edge to run UI tests

WebDriverManager downloads a matching browser driver when needed. The API tests call SWAPI and do not need a browser.

## Run tests

Run the full suite (Chrome opens visibly by default):

```bash
mvn test
```

Run tests in headless mode, choose a browser, or select a test class or method:

```bash
mvn test -Dheadless=true
mvn test -Dbrowser=firefox -Dheadless=true
mvn test -Dtest=PeopleApiTest
mvn test -Dtest=LoginTest
mvn test -Dtest=CheckoutTest#shopperCanCompleteAnOrder
```

The UI tests start and close a browser for each test. The API tests need network access to `swapi.dev`.

## Allure report

After running the tests, create the HTML report:

```bash
mvn allure:report
```

Open `target/allure-report/index.html`. Raw Allure results are stored in `target/allure-results`. The first report generation may need network access to download the Allure command-line tool.

## Configuration

Defaults are in `src/main/resources/config.properties`. Override a value with a Maven property or environment variable. Precedence is: JVM/Maven property, environment variable, then the properties file.

```bash
mvn test -Dbrowser=edge -Dheadless=true -Dtimeout.seconds=30
```

| Setting | Default | Environment variable |
| --- | --- | --- |
| `browser` | `chrome` | `BROWSER` |
| `headless` | `false` | `HEADLESS` |
| `base.url` | `https://www.saucedemo.com/` | `BASE_URL` |
| `api.base.url` | `https://swapi.dev/api` | `API_BASE_URL` |
| `timeout.seconds` | `15` | `TIMEOUT_SECONDS` |
| `page.load.timeout.seconds` | `30` | `PAGE_LOAD_TIMEOUT_SECONDS` |
| `user.standard.username` | `standard_user` | `USER_STANDARD_USERNAME` |
| `user.standard.password` | `secret_sauce` | `USER_STANDARD_PASSWORD` |
| `user.locked-out.username` | `locked_out_user` | `USER_LOCKED_OUT_USERNAME` |
| `user.locked-out.password` | `secret_sauce` | `USER_LOCKED_OUT_PASSWORD` |

`browser` accepts `chrome`, `firefox`, or `edge`. The explicit wait timeout for page elements and the page-load timeout are independent.

## Tests

| Test | What it checks |
| --- | --- |
| `LoginTest.standardUserReachesTheCatalog` | A standard user reaches the six-product catalog with an empty cart. |
| `LoginTest.lockedOutUserIsRejected` | A locked-out user sees an error and stays on the login page. |
| `LoginTest.unknownCredentialsAreRejected` | Unknown credentials are rejected. |
| `LoginTest.signedInUserCanLogOut` | A signed-in user can log out and return to the login form. |
| `CatalogTest.productsSortByPriceLowToHigh` | Sorting by price orders products and prices from low to high. |
| `CartTest.addedProductCanBeRemoved` | A backpack appears in the cart with the correct price and can be removed. |
| `CheckoutTest.shopperCanCompleteAnOrder` | A two-product order has the expected items, totals, and confirmation. |
| `CheckoutTest.checkoutRequiresCustomerInformation` | Checkout without a first name shows a validation error. |
| `PeopleApiTest.listsPeople` | The people endpoint returns the expected count and first page. |
| `PeopleApiTest.returnsPersonById` | Character details match the expected data for Luke Skywalker (ID 1) and Darth Vader (ID 4). |

API responses are mapped to Java models and checked with AssertJ soft assertions.

## Project structure

- `com.ecosio.config`: application and test settings
- `com.ecosio.driver`: browser selection, creation, and lifecycle
- `com.ecosio.saucedemo.pages`: Selenium page objects
- `com.ecosio.saucedemo.model`: UI test data models
- `com.ecosio.swapi`: shared HTTP client and people endpoints
- `src/test/java`: UI and API tests
