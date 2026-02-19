package com.automation.steps;

import com.automation.driver.DriverFactory;
import com.automation.pages.LoginPage;
import com.automation.pages.DashboardPage;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import com.automation.Application;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step Definitions for Login feature
 */
@SpringBootTest
//@ContextConfiguration(classes = Application.class)
public class LoginSteps {

    private static final Logger logger = LoggerFactory.getLogger(LoginSteps.class);

    @Autowired
    private DriverFactory driverFactory;

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Before
    public void setUp() {
        logger.info("Setting up WebDriver...");
        driver = driverFactory.initializeDriver();
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
    }

    @After
    public void tearDown() {
        logger.info("Tearing down WebDriver...");
        driverFactory.quitDriver();
    }

    @Given("User navigates to login page")
    public void userNavigatesToLoginPage() {
        String url = "https://practicetestautomation.com/practice-test-login/";
        loginPage.navigateTo(url);
        logger.info("Navigated to login page");
    }

    @When("User enters username {string}")
    public void userEntersUsername(String username) {
        loginPage.enterUsername(username);
        logger.info("Username entered: {}", username);
    }

    @When("User enters password {string}")
    public void userEntersPassword(String password) {
        loginPage.enterPassword(password);
        logger.info("Password entered");
    }

    @When("User clicks login button")
    public void userClicksLoginButton() {
        loginPage.clickLoginButton();
        logger.info("Login button clicked");
    }

    @When("User login with credentials {string} and {string}")
    public void userLoginWithCredentials(String username, String password) {
        loginPage.login(username, password);
        logger.info("Login performed with credentials");
    }

    @Then("Login should be successful")
    public void loginShouldBeSuccessful() {
        try {
            Thread.sleep(2000); // Wait for page to load
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after successful login");
        logger.info("Login verified as successful");
    }

    @Then("Login page should be displayed")
    public void loginPageShouldBeDisplayed() {
        assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
        logger.info("Login page verified");
    }

    @Then("Error message should be displayed")
    public void errorMessageShouldBeDisplayed() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        logger.info("Error verification in progress");
        // You can add specific error message verification here
    }
}

