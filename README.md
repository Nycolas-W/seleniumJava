## Selenium Java Test Automation

UI test automation project for the [EA App](https://eaapp.somee.com/), using Selenium webdriver, Java, TestNG

## Tech Stack
- JAVA (JDK 17)
- TestNG
- Maven
- Firefox

## Structure of the Project
- main/java/pages -  # Page Objects (HomePage, LoginPage, EmployeeListPage, CreateEmployeePage)

- main/java/extensions - # Extensions package-info, UIElementExtension(Method declaration like performEnterText or performDropDownByText)

## Test Cover
- Login with valid credentials
- Create a new employee
- Log off

## Prerequisites

- JDK installed and `JAVA_HOME` set
- Maven installed
- Firefox installed

## Setup

```bash
git clone https://github.com/Nycolas-W/seleniumJava.git
cd seleniumJava
mvn clean install -DskipTests
```

## Running the Tests

**From Eclipse:** right-click `testNG.xml` > **Run As > TestNG Suite**

## Test Data

Credentials are passed as parameters in `testNG.xml`:

```xml
<parameter name="UserName" value="admin"/>
<parameter name="Password" value="password"/>
```

## Notes

- Tests must be run through the `testNG.xml` suite because they use `@Parameters`.
- Reports are generated in the `test-output/` folder.

## Author

- [GitHub](https://github.com/Nycolas-W)