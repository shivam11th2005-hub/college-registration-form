COLLEGE FORM - SELENIUM + TESTNG PROJECT

Project contents:
- BaseTest.java: starts a local test server and Chrome once per suite, reloads the page before each test, and closes resources after the suite.
- CollegeRegistrationTest.java: contains 8 TestNG test methods.
- college-registration.html: sample college registration form used by the tests.
- testng.xml: TestNG suite configuration.
- pom.xml: Maven dependencies and test configuration.

REQUIREMENTS
1. Java 17 or later
2. Maven
3. Google Chrome
4. Eclipse (optional)

RUN IN ECLIPSE
1. Extract the ZIP file.
2. Open Eclipse and choose File > Import > Existing Maven Projects.
3. Select the extracted project folder.
4. Wait for Maven dependencies to download.
5. Right-click the project > Run As > Maven test.

RUN FROM TERMINAL
Open a terminal in the project folder and run:
    mvn clean test

EXPECTED TEST METHODS
1. textFieldTest
2. buttonAndSubmitTest
3. checkboxTest
4. clickRadioAndDropdownTest
5. keyboardKeysTest
6. navigationTest
7. manageWindowAndCookiesTest
8. windowsHandleTest

IMPORTANT NOTES
- The cookie test uses the local test website instead of example.com. This avoids an external internet dependency and ensures the cookie is created for the correct domain.
- Selenium Manager (included with modern Selenium) normally manages the matching ChromeDriver automatically. If your environment blocks driver downloads, configure ChromeDriver separately.
- Each test starts with the registration page reloaded by @BeforeMethod. The browser itself remains open for the suite and is closed by @AfterSuite.
